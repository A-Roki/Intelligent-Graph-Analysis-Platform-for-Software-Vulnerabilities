import argparse
import multiprocessing
import os

import openai
import pymysql
import requests
import tiktoken
import time


class GPT4Wrapper:
    def __init__(self, model_name="gpt-3.5-turbo"):
        self.model_name = model_name
        self.tokenizer = tiktoken.encoding_for_model(self.model_name)
        openai.api_key = 'CHANGE_ME'

    def make_query_args(self, user_str, n_query=1):
        query_args = {
            "model": self.model_name,
            "temperature": 0.1,
            "response_format": {"type": "json_object"},
            "messages": [
                {
                    "role": "system",
                    "content": "You are a helpful assistant designed to output JSON. Answer as concisely as possible.",
                },
                {"role": "user", "content": user_str},
            ],
            "n": n_query,
        }
        return query_args

    def compute_num_tokens(self, user_str: str) -> int:
        return len(self.tokenizer.encode(user_str))

    def send_query(self, user_str, n_query=1):
        print(f"# tokens sent to GPT: {self.compute_num_tokens(user_str)}")
        query_args = self.make_query_args(user_str, n_query)
        completion = openai.ChatCompletion.create(**query_args)
        result = completion.choices[0]["message"]["content"]
        return result


def _argparse():
    parser = argparse.ArgumentParser(description='user guide for YXYGPT')
    parser.add_argument('-p', '--path', required=True, type=str)
    parser.add_argument('-id', '--llmID', required=True, type=str)
    parser.add_argument('-m', '--model', required=False, type=str, default="gpt-3.5-turbo-1106")
    return parser.parse_args()


def init_db():
    # return pymysql.connect(
    #     host="rm-bp14kb8nr5hnq8kkkzo.mysql.rds.aliyuncs.com",
    #     port=3306,
    #     user='yxy',  # 在这里输入用户名
    #     password='CHANGE_ME',  # 在这里输入密码
    #     database='rissplat',
    #     charset='utf8mb4'
    # )  # 连接数据库
    return pymysql.connect(
        host="124.156.201.114",
        port=3306,
        user='root',  # 在这里输入用户名
        password='CHANGE_ME',  # 在这里输入密码
        database='rissplat',
        charset='utf8mb4'
    )  # 连接数据库


def update_vul_llm_db_state(llm_id: str, state: int):
    db = init_db()
    cursor = db.cursor()  # 创建游标对象
    update_sql = "UPDATE rissplat.vul_llm SET state = %s WHERE llmID = %s;"

    try:
        value = (state, llm_id)
        cursor.execute(update_sql, value)
        db.commit()
    except Exception as e:
        print(f"GPT->update_vul_llm_db_state: unable to update data {e}")
    finally:
        cursor.close()
        db.close()


def update_vul_llm_db_finish(llm_id: str, state: int, result: str, model_name: str):
    db = init_db()
    cursor = db.cursor()  # 创建游标对象
    update_sql = "UPDATE rissplat.vul_llm SET finishTime = CURRENT_TIMESTAMP, state = %s, model = %s, result = %s WHERE llmID = %s;"

    try:
        value = (state, model_name, result, llm_id)
        cursor.execute(update_sql, value)
        db.commit()
    except Exception as e:
        print(f"GPT->update_vul_llm_db_finish: unable to update data {e}")
    finally:
        cursor.close()
        db.close()


def gpt_task(model_name: str, final_query: str, llm_id: str):
    start_time = time.time()
    wrapper = GPT4Wrapper(model_name=model_name)
    response = wrapper.send_query(final_query, n_query=1)
    end_time = time.time()
    execution_time = end_time - start_time
    format_result = str(response).strip().replace(" ", "").replace("\n", "").replace("\t", "")
    print(format_result)
    print(f"函数执行时间为: {execution_time} 秒")
    # 处理完成，state置1，result放gpt返回内容
    update_vul_llm_db_finish(llm_id, 1, format_result, model_name)


def main():
    parser = _argparse()
    file_path = parser.path
    llm_id = parser.llmID
    model = parser.model

    if file_path.startswith("http://") or file_path.startswith("https://"):
        # 由于数据库直接存代码存不下，采取文件路径读，然后和prompt拼接
        response = requests.get(file_path)
        if response.status_code == 200:
            file_content = response.text
        else:
            # 处理出错，state置3，result放错误内容
            update_vul_llm_db_finish(llm_id, 3, "url文件获取失败")
            return
    else:
        if os.path.exists(file_path):
            with open(file_path, 'r', encoding='utf-8') as file:
                file_content = file.read()
        else:
            # 处理出错，state置3，result放错误内容
            update_vul_llm_db_finish(llm_id, 3, "本地文件不存在")
            return
    print(f"token====>{len(tiktoken.encoding_for_model(model).encode(str(file_content)))}")
    if len(tiktoken.encoding_for_model(model).encode(str(file_content))) < 32768:
        vulnerable_prompt = """\n##
你是一位经验丰富的软件安全专家，请先判断以上代码是否包含漏洞。

如果没有漏洞：
直接返回json，内容为{"result": 0}。

如果有漏洞，请识别所有的漏洞(单个漏洞需符合以下标准)：
其CWE类型(CWE-[])放入“type”中，CWE类型的介绍(提炼漏洞内容的关键信息，15字以内)放入“commonMsg”中，该CWE类型的漏洞后果放入“consequence”中，漏洞可疑行号(限制number类型，可以不止一行，如果有多行用英文逗号分隔)放入“line”中，“针对函数的漏洞分析”放入“detailMsg”中，“漏洞CVSS严重度分数”(限制number类型，尽可能根据CWE类型估算，如确实无法计算此项则为"noinfo")放入“cvss”中。
最终返回json，格式为{"result":1,"vuls":[{"type":"xx","commonMsg":"xx","consequence":"xx","line":"xx","detailMsg":"xx","cvss":"xx"},{"type":"xx","commonMsg":"xx","consequence":"xx","line":"xx","detailMsg":"xx","cvss":"xx"}]}，无需包含多余内容，json中除"type"和"line"之外，都要用中文回答，但要保留漏洞名称、类别等英文的专业术语。"""
#         vulnerable_prompt = """##\n你是一位经验丰富的软件安全专家，请告诉我代码中包含的CWE类型和cvss分数，cvss分数根据CWE类型做出估计即可"""
        final_query = file_content + vulnerable_prompt

        try:
            # 开始处理，state置2
            update_vul_llm_db_state(llm_id, 2)
            # 创建一个新的进程来执行耗时函数   能跑通的模型->gpt-3.5-turbo   gpt-3.5-turbo-1106  gpt-4-1106-preview
            process = multiprocessing.Process(target=gpt_task, args=(model, final_query, llm_id))
            # 启动进程
            process.start()
            # 等待最多240秒，如果超时则中断进程
            process.join(timeout=240)
            # 检查进程是否仍在运行
            if process.is_alive():
                # 终止第一个进程
                process.terminate()
                process.join()
                # 创建3.5的保障调用
                process2 = multiprocessing.Process(target=gpt_task, args=("gpt-3.5-turbo-1106", final_query, llm_id))
                # 启动进程
                process2.start()
                # 等待最多120秒，如果超时则中断进程
                process2.join(timeout=120)
                # 处理超时，state置4
                update_vul_llm_db_state(llm_id, 4)
                # 终止进程
                process2.terminate()
                process2.join()
        except Exception as e:
            # 处理出错，state置3，result放错误内容
            update_vul_llm_db_finish(llm_id, 3, e)
    else:
        # token超4k，state置5
        update_vul_llm_db_state(llm_id, 5)


if __name__ == "__main__":
    main()
