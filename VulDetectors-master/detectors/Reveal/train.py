import datetime
import sys
import uuid

from tap import Tap

# sys.path.append('/Users/yangxinye/Documents/yanjiusheng/keyan/VulDetectors-master')
# sys.path.append('C:\\VulDetectors-master')

from detectors.Reveal.model import ClassifyModel
from detectors.Reveal.util import RevealUtil
from detectors.Reveal.configurations import model_args, data_args, train_args
from global_defines import get_dataloader, get_dataloader_test

import pymysql
from typing import List, Dict
from time import time
from tqdm import tqdm, trange
import sys
import os
import json
import shutil
from sklearn import metrics
import numpy as np
from gensim.models import Word2Vec

import torch
from torch import nn
from torch.optim import Adam
from torch_geometric.data import Batch, Data

from fastapi import APIRouter, Path, Query, Cookie, Header
from global_defines import vul_types, cur_dir, device, num_classes, cur_vul_type_idx

detectApp = APIRouter()


class TrainUtil(object):
    def __init__(self, w2v_model: Word2Vec, gnnNets: ClassifyModel, json_path: str):
        self.w2v_model: Word2Vec = w2v_model
        self.gnnNets: ClassifyModel = gnnNets
        self.reveal_util: RevealUtil = RevealUtil(w2v_model, gnnNets)

        # self.train_positive: List[Dict] = json.load(
        #     open(os.path.join(data_args.dataset_dir, "function/train_vuls.json"),
        #          'r', encoding='utf-8'))
        # self.train_negative: List[Dict] = json.load(
        #     open(os.path.join(data_args.dataset_dir, "function/train_nors.json"),
        #          'r', encoding='utf-8'))
        # self.val_positive: List[Dict] = json.load(
        #     open(os.path.join(data_args.dataset_dir, "function/val_vuls.json"),
        #          'r', encoding='utf-8'))
        # self.val_negative: List[Dict] = json.load(
        #     open(os.path.join(data_args.dataset_dir, "function/val_nors.json"),
        #          'r', encoding='utf-8'))
        # self.test_positive: List[Dict] = json.load(
        #     open(os.path.join(data_args.dataset_dir, "function/test_vuls.json"),
        #          'r', encoding='utf-8'))
        # self.test_negative: List[Dict] = json.load(
        #     open(os.path.join(data_args.dataset_dir, "function/test_nors.json"),
        #          'r', encoding='utf-8'))
        # self.test_yxy: List[Dict] = json.load(
        #     open(os.path.join(data_args.dataset_dir, "function/result_yxy_bd91b20e-bee7-11ed-891c-82b2d61b5f54.json"),
        #          'r', encoding='utf-8'))
        self.test_yxy: List[Dict] = json.load(open(json_path, 'r', encoding='utf-8'))

    def save_best(self, epoch, eval_f1, is_best):
        print('saving....')
        self.gnnNets.to('cpu')
        state = {
            'net': self.gnnNets.state_dict(),
            'epoch': epoch,
            'f1': eval_f1
        }
        pth_name = f"{model_args.model_dir}/{model_args.model_name}_{model_args.detector}_latest.pth"
        best_pth_name = f'{model_args.model_dir}/{model_args.model_name}_{model_args.detector}_best.pth'
        ckpt_path = os.path.join(model_args.model_dir, pth_name)
        torch.save(state, ckpt_path)
        if is_best:
            shutil.copy(ckpt_path, os.path.join(model_args.model_dir, best_pth_name))
        self.gnnNets.to(model_args.device)

    def evaluate(self, eval_dataloader):
        '''
        :param eval_dataloader: 数据集
        :param gnnNets:分类模型
        :return:
        '''
        acc = []
        recall = []
        precision = []
        f1 = []
        self.gnnNets.eval()
        with torch.no_grad():
            for batch_graph_info in eval_dataloader:
                batch_data = [self.reveal_util.generate_initial_graph_embedding(graph_info) for graph_info in
                              batch_graph_info]
                batch = Batch.from_data_list(batch_data)
                batch.to(data_args.device)
                logits = self.gnnNets(data=batch)

                ## record
                _, prediction = torch.max(logits, -1)
                acc.append(metrics.accuracy_score(batch.y.cpu().numpy(), prediction.cpu().numpy()))
                recall.append(metrics.recall_score(batch.y.cpu().numpy(), prediction.cpu().numpy(), zero_division=0))
                precision.append(
                    metrics.precision_score(batch.y.cpu().numpy(), prediction.cpu().numpy(), zero_division=0))
                f1.append(metrics.f1_score(batch.y.cpu().numpy(), prediction.cpu().numpy(), zero_division=0))

            eval_state = {
                'acc': np.average(acc),
                'recall': np.average(recall),
                'precision': np.average(precision),
                'f1': np.average(f1)
            }

        return eval_state

    def test(self):
        # load model
        checkpoint = torch.load(
            os.path.join(model_args.model_dir, f'{model_args.model_name}_{model_args.detector}_best.pth'))
        self.gnnNets.load_state_dict(checkpoint['net'])

        # embedding data
        print("start embedding data=================")
        start_time = time()
        test_vul_graph_infos = [self.reveal_util.generate_initial_training_datas(sample) for sample in
                                tqdm(self.test_positive, desc="generating feature for vul sample", file=sys.stdout)]
        test_nor_graph_infos = [self.reveal_util.generate_initial_training_datas(sample) for sample in
                                tqdm(self.test_negative, desc="generating feature for normal sample", file=sys.stdout)]
        end_time = time()
        spent_time = end_time - start_time
        print(f"embedding spent time: {spent_time // 3600}h-{(spent_time % 3600) // 60}m-{(spent_time % 3600) % 60}s")

        labels = []
        predictions = []
        test_dataloader = get_dataloader(test_vul_graph_infos, test_nor_graph_infos, data_args.batch_size)
        self.gnnNets.eval()
        print('start testing model==================')
        test_start_time = time()
        with torch.no_grad():
            for batch_graph_info in test_dataloader:
                batch_data = [self.reveal_util.generate_initial_graph_embedding(graph_info) for graph_info in
                              batch_graph_info]
                batch = Batch.from_data_list(batch_data)
                batch.to(model_args.device)
                probs = self.gnnNets(data=batch)

                # record
                _, prediction = torch.max(probs, -1)
                labels.extend(batch.y.cpu().tolist())
                predictions.extend(prediction.cpu().tolist())

        print(labels)
        print(predictions)

        cm = metrics.confusion_matrix(labels, predictions)
        TN, FP, FN, TP = cm[0, 0], cm[0, 1], cm[1, 0], cm[1, 1]
        FNR = FN / (TP + FN)
        FPR = FP / (FP + TN)

        test_end_time = time()
        test_spent_time = test_end_time - test_start_time
        print(
            f"training spent time: {test_spent_time // 3600}h-{(test_spent_time % 3600) // 60}m-{(test_spent_time % 3600) % 60}s")

        print(f"Acc: {metrics.accuracy_score(labels, predictions):.3f} |"
              f"Recall: {metrics.recall_score(labels, predictions, zero_division=0):.3f} |"
              f"Precision: {metrics.precision_score(labels, predictions, zero_division=0):.3f} |"
              f"F1: {metrics.f1_score(labels, predictions, zero_division=0):.3f} |"
              f"FNR: {FNR:.3f} |"
              f"FPR: {FPR:.3f} |"
              )

    """
        YXY RISSPLAT漏洞检测预测用
        使用了自定义文件输入test_yxy_infos（读文件部分待改造）
        generate_initial_training_datas返回值加入了文件名和函数名便于漏洞报告输出
        get_dataloader_test参数改为一个，并且不打乱
    """

    def mytest(self):
        # load model
        checkpoint = torch.load(
            os.path.join(model_args.model_dir, f'{model_args.model_name}_{model_args.detector}_best.pth'))
        self.gnnNets.load_state_dict(checkpoint['net'])

        # embedding data
        print("start embedding data=================")
        start_time = time()

        test_yxy_infos = [self.reveal_util.generate_initial_training_datas(sample) for sample in
                          tqdm(self.test_yxy, desc="generating feature for yxy sample", file=sys.stdout)]

        end_time = time()
        spent_time = end_time - start_time
        print(f"embedding spent time: {spent_time // 3600}h-{(spent_time % 3600) // 60}m-{(spent_time % 3600) % 60}s")

        labels = []
        predictions = []
        file_names = []
        function_names = []

        # test_dataloader = get_dataloader(test_vul_graph_infos, test_nor_graph_infos, data_args.batch_size)        # 原本有这行
        test_dataloader = get_dataloader_test(test_yxy_infos, data_args.batch_size)

        self.gnnNets.eval()
        print('start testing model==================')
        test_start_time = time()
        with torch.no_grad():
            for batch_graph_info in test_dataloader:
                batch_data = [self.reveal_util.generate_initial_graph_embedding(graph_info) for graph_info in
                              batch_graph_info]
                batch = Batch.from_data_list(batch_data)
                batch.to(model_args.device)
                probs = self.gnnNets(data=batch)

                # record
                _, prediction = torch.max(probs, -1)
                # labels.extend(batch.y.cpu().tolist())     # 原本有这行
                predictions.extend(prediction.cpu().tolist())
                file_names.extend(graph_info[3] for graph_info in batch_graph_info)
                function_names.extend(graph_info[4] for graph_info in batch_graph_info)

        # print(len(predictions), predictions)
        # print(len(file_names), file_names)
        # print(len(function_names), function_names)

        vul_detect_result = []
        for x, y, z in zip(predictions, file_names, function_names):
            if x == 1:
                vul_detect_result.append(DetectResult(x, y.split('~@~')[0], z))
        test_end_time = time()
        test_spent_time = test_end_time - test_start_time
        print(f"testing spent time: {test_spent_time // 3600}h-{(test_spent_time % 3600) // 60}m-{(test_spent_time % 3600) % 60}s")
        return detect2json(vul_detect_result)

    def train(self):
        print("start embedding data=================")
        start_time = time()
        train_vul_graph_infos = [self.reveal_util.generate_initial_training_datas(sample) for sample in
                                 tqdm(self.train_positive, desc="generating feature for train vul sample",
                                      file=sys.stdout)]
        train_nor_graph_infos = [self.reveal_util.generate_initial_training_datas(sample) for sample in
                                 tqdm(self.train_negative, desc="generating feature for train normal sample",
                                      file=sys.stdout)]
        val_vul_graph_infos = [self.reveal_util.generate_initial_training_datas(sample) for sample in
                               tqdm(self.val_positive, desc="generating feature for val vul sample",
                                    file=sys.stdout)]
        val_nor_graph_infos = [self.reveal_util.generate_initial_training_datas(sample) for sample in
                               tqdm(self.val_negative, desc="generating feature for val normal sample",
                                    file=sys.stdout)]
        end_time = time()
        spent_time = end_time - start_time
        print(f"embedding spent time: {spent_time // 3600}h-{(spent_time % 3600) // 60}m-{(spent_time % 3600) % 60}s")

        path = os.path.join(model_args.model_dir, f'{model_args.model_name}_{model_args.detector}_best.pth')
        if os.path.exists(path):
            checkpoint = torch.load(path)
            self.gnnNets.load_state_dict(checkpoint['net'])

        print('start training model==================')
        rate = len(self.train_negative) / len(self.train_positive)
        weight_ce = torch.FloatTensor([1, rate]).to(model_args.device)
        criterion = nn.CrossEntropyLoss(weight=weight_ce)
        optimizer = Adam(self.gnnNets.parameters(), lr=train_args.learning_rate, weight_decay=train_args.weight_decay,
                         betas=(0.9, 0.999))
        # save path for model
        best_f1 = 0
        early_stop_count = 0

        train_start_time = time()

        for epoch in range(train_args.max_epochs):
            print(f"epoch: {epoch} start===================")
            epoch_start_time = time()
            acc = []
            recall = []
            precision = []
            f1 = []
            loss_list = []
            self.gnnNets.train()
            train_dataloader = get_dataloader(train_vul_graph_infos, train_nor_graph_infos, data_args.batch_size)
            for i, batch_graph_info in enumerate(train_dataloader):
                batch_data = [self.reveal_util.generate_initial_graph_embedding(graph_info) for graph_info in
                              batch_graph_info]

                batch = Batch.from_data_list(batch_data)
                batch.to(model_args.device)
                logits = self.gnnNets(data=batch)
                loss = criterion(logits, batch.y)

                # optimization
                optimizer.zero_grad()
                loss.backward()
                torch.nn.utils.clip_grad_value_(self.gnnNets.parameters(), clip_value=2.0)
                optimizer.step()

                ## record
                _, prediction = torch.max(logits, -1)
                loss_list.append(loss.item())
                acc.append(metrics.accuracy_score(batch.y.cpu().numpy(), prediction.cpu().numpy()))
                recall.append(metrics.recall_score(batch.y.cpu().numpy(), prediction.cpu().numpy(), zero_division=0))
                precision.append(
                    metrics.precision_score(batch.y.cpu().numpy(), prediction.cpu().numpy(), zero_division=0))
                f1.append(
                    metrics.f1_score(batch.y.cpu().numpy(), prediction.cpu().numpy(), zero_division=0)
                )
            # report train msg
            print(f"Train Epoch:{epoch}  |Loss: {np.average(loss_list):.3f} | "
                  f"Acc: {np.average(acc):.3f} |"
                  f"Recall: {np.average(recall):.3f} |"
                  f"Precision: {np.average(precision):.3f} |"
                  f"F1: {np.average(f1):.3f}")

            # report eval msg
            batch_dataloader = get_dataloader(val_vul_graph_infos, val_nor_graph_infos,
                                              batch_size=data_args.batch_size)
            eval_state = self.evaluate(batch_dataloader)
            print(
                f"Eval Epoch: {epoch} | Acc: {eval_state['acc']:.3f} | Recall: {eval_state['recall']:.3f} "
                f"| Precision: {eval_state['precision']:.3f} | F1: {eval_state['f1']:.3f}")

            # only save the best model
            is_best = (eval_state['f1'] > best_f1)

            if eval_state['f1'] > best_f1:
                early_stop_count = 0
            else:
                early_stop_count += 1

            if early_stop_count > train_args.early_stopping:
                break

            if is_best:
                best_f1 = eval_state['f1']
                early_stop_count = 0
            if is_best or epoch % train_args.save_epoch == 0:
                self.save_best(epoch, eval_state['f1'], is_best)

            epoch_end_time = time()
            epoch_spent_time = epoch_end_time - epoch_start_time
            print(
                f"epoch spent time: {epoch_spent_time // 3600}h-{(epoch_spent_time % 3600) // 60}m-{(epoch_spent_time % 3600) % 60}s")

        train_end_time = time()
        train_spent_time = train_end_time - train_start_time
        print(
            f"training spent time: {train_spent_time // 3600}h-{(train_spent_time % 3600) // 60}m-{(train_spent_time % 3600) % 60}s")
        print(f"The best validation f1 is {best_f1}.")

    def choose_datas(self):
        # load model
        checkpoint = torch.load(
            os.path.join(model_args.model_dir, f'{model_args.model_name}_{model_args.detector}_best.pth'))
        self.gnnNets.load_state_dict(checkpoint['net'])
        exported_datas = []
        self.gnnNets.eval()

        # embedding data
        print("start embedding data=================")
        start_time = time()
        import sys
        test_vul_graph_infos = [self.reveal_util.generate_initial_training_datas(sample) for sample in
                                tqdm(self.test_positive, desc="embedding data", file=sys.stdout)]
        end_time = time()
        spent_time = end_time - start_time
        print(f"embedding spent time: {spent_time // 3600}h-{(spent_time % 3600) // 60}m-{(spent_time % 3600) % 60}s")

        for idx in trange(len(test_vul_graph_infos), desc="selecting data", file=sys.stdout):
            if len(self.test_positive[idx]["nodes"]) < 10:
                continue
            graph_info = test_vul_graph_infos[idx]
            data: Data = self.reveal_util.generate_initial_graph_embedding(graph_info)
            batch = Batch.from_data_list([data])
            batch.to(model_args.device)
            probs = self.gnnNets(data=batch)

            # record
            _, prediction = torch.max(probs, -1)
            if prediction.cpu() == 0:  # 过滤掉被错误分类的结点
                continue

            exported_datas.append(self.test_positive[idx])

        print(len(exported_datas))
        json.dump(exported_datas, open(os.path.join(data_args.dataset_dir, "function/explain_reveal.json"), 'w'
                                       , encoding='utf-8'), indent=2)


# YXY
class DetectResult:
    def __init__(self, label, file_name, function_name):
        self.label = label
        self.file_name = file_name
        self.function_name = function_name


# YXY
def detect2json(res: Dict):
    final = []
    for item in res:
        temp = {'label': item.label, 'file_name': item.file_name, 'function_name': item.function_name}
        final.append(temp)
    return final


@detectApp.get('/detector')
def vul_detect(vul_type: int, json_path: str, result_path: str, vul_detect_id: str):
    type = vul_types[vul_type]

    class ModelParser(Tap):
        pretrain_word2vec_model: str = f"{cur_dir}/models/{type}/word/w2v.model"
        vector_size: int = 100  # 图结点的向量维度
        hidden_size: int = 256  # GNN隐层向量维度
        layer_num: int = 3  # GNN层数
        num_classes: int = num_classes
        model_dir = f"{cur_dir}/models/{type}/model/"
        device = device
        model_name = 'ggnn'
        detector = 'reveal'

    my_model_args = ModelParser().parse_args(known_only=True)

    pretrain_model = Word2Vec.load(my_model_args.pretrain_word2vec_model)
    reveal_model: ClassifyModel = ClassifyModel()
    reveal_model.to(my_model_args.device)
    train_util = TrainUtil(pretrain_model, reveal_model, json_path)  # 动态指定json文件路径

    db = pymysql.connect(
        host="rm-bp14kb8nr5hnq8kkkzo.mysql.rds.aliyuncs.com",
        port=3306,
        user='yxy',  # 在这里输入用户名
        password='CHANGE_ME',  # 在这里输入密码
        database='rissplat',
        charset='utf8mb4'
    )  # 连接数据库

    cursor = db.cursor()  # 创建游标对象
    update_sql = "UPDATE rissplat.vul_detect SET finalSrc = %s, finalTime = CURRENT_TIMESTAMP, state = %s, result = %s WHERE detectID = %s;"

    try:
        res = train_util.mytest()
        # print(json.dumps(res))  # 存入文件，数据库存服务器文件路径，前端读文件再处理json展示

        # output_dir = "/Users/yangxinye/Documents/yanjiusheng/keyan/AST/"
        # output_file = output_dir + "detect_result_" + str(uuid.uuid1()) + ".json"
        # output_file = result_path + "detect_result.json"
        json.dump(res, open(result_path, 'w', encoding='utf-8'), indent=2)

        value = ("https://rissplat.dingdang.tech/DetectDataBunch/" + vul_detect_id + "/detect_result.json", "2", "", vul_detect_id)
        try:
            cursor.execute(update_sql, value)
            db.commit()
        except Exception as e:
            print(f"VulDetectors-master2: unable to update data {e}")

        return {'message': 'success'}  # 'content': res
    except Exception as e:
        # VulDetector出错
        value = ("", "3", e, vul_detect_id)
        try:
            cursor.execute(update_sql, value)
            db.commit()
        except Exception as e:
            print(f"VulDetectors-master3: unable to update data {e}")
        return {'message': 'fail', 'content': e}
    finally:
        cursor.close()
        db.close()


if __name__ == '__main__':
    pretrain_model = Word2Vec.load(model_args.pretrain_word2vec_model)
    reveal_model: ClassifyModel = ClassifyModel()
    reveal_model.to(model_args.device)
    train_util = TrainUtil(pretrain_model, reveal_model)
    # train_util.choose_datas()
    # train_util.train()
    train_util.mytest()
