import datetime
import re
from typing import Set, List, Dict

from mainTool.CPG import *
import argparse
import sys
import os
import json
import uuid
import pymysql
import requests

from fastapi import APIRouter, Path, Query, Cookie, Header
from typing import Optional, List
from pydantic import BaseModel, Field

analyzerApp = APIRouter()

suffixs: Set[str] = {'c', 'cxx', 'c++', 'cpp', 'cc', 'cp', 'hxx', 'h', 'hpp'}


def show_files(base_path, all_files: List[str]):
    """
    遍历当前目录所有py文件及文件夹
    :param path:
    :param all_files:
    """
    file_list = os.listdir(base_path)
    # 准备循环判断每个元素是否是文件夹还是文件，是文件的话，把名称传入list，是文件夹的话，递归
    for file in file_list:
        # 利用os.path.join()方法取得路径全名，并存入cur_path变量，否则每次只能遍历一层目录
        cur_path = os.path.join(base_path, file)
        # 判断是否是文件夹
        if "__MACOSX" in cur_path:
            print("跳过__MACOSX")
            continue
        elif os.path.isdir(cur_path):
            show_files(cur_path, all_files)
        else:
            suffix = file.split('.')[-1]
            if suffix in suffixs:
                all_files.append(cur_path)
    # print(all_files)


def _argparse():
    parser = argparse.ArgumentParser(description='user guide for CppCodeAnalyzer')
    parser.add_argument('-f', '--file', required=False, type=str,
                        help='specify c file to be parsed')
    parser.add_argument('-d', '--dir', required=False, type=str,
                        help='specify dir which contains source files to be parsed')
    parser.add_argument('-c', '--calleeInfos', required=False, type=str,
                        help='specify dir which contains source files to be parsed',
                        default="resources/calleeInfos.json")
    parser.add_argument('-o', '--output', required=False, type=str, help='specify dir which store parsing results')
    return parser.parse_args()


# 原本用的是os.path.sep分割，由于http传参不能用右斜杠和Windows的分隔符冲突，所以函数中指定"/"分割
@analyzerApp.get('/analyzer')
async def analyzer(file_path: str, vul_detect_id: str):
    # parser = _argparse()  # main这里引入命令行参数函数
    # print(parser.file)
    # print(parser.dir)
    # print(file_path)

    # # 参数解析过程
    # if parser.file is None and parser.dir is None:
    #     sys.stderr.write("please specify file or dir to parse")
    #     exit(-1)
    # elif parser.file is not None and parser.dir is not None:
    #     sys.stderr.write("please do not specify file and dir in the same time")
    #     exit(-1)
    if file_path is None:
        print("please specify file to parse")
        exit(-1)

    potential_output_dir = ""  # 默认解析结果存放的文件夹位置
    file2parse: List[str] = list()
    # 如果指定检测一个文件，那么默认解析结果存放在输入文件同一个文件夹下
    # if parser.file is not None:
    #     parts: List[str] = parser.file.split(os.path.sep)
    #     potential_output_dir = os.path.sep.join(parts[:-1])
    #     file2parse.append(parser.file)
    # # 指定检测文件夹，那么解析结果存放在该文件夹下
    # elif parser.dir is not None:
    #     potential_output_dir = parser.dir
    #     show_files(potential_output_dir, file2parse)

    # if file_path is not None:
    if not os.path.isdir(file_path):
        parts: List[str] = file_path.split("/")
        potential_output_dir = "/".join(parts[:-1])
        file2parse.append(file_path)
    else:
        show_files(file_path, file2parse)

    if len(file2parse) == 0:
        sys.stderr.write("the dir must at least contains one c file")
        exit(-1)

    # output_dir = "/Users/yangxinye/Documents/yanjiusheng/keyan/AST/"
    # output_dir = "E:\\ForRISS\\PY\\"

    # 没有设定解析结果存放位置的话就用默认值
    # if parser.output is not None:
    #     output_dir = parser.output
    # else:
    #     output_dir = potential_output_dir

    # 加载callee信息
    calleeInfs: Dict[str, Dict] = json.load(open('resources/calleeInfos.json', 'r', encoding='utf-8'))
    calleeInfos: CalleeInfos = initialCalleeInfos(calleeInfs)

    converter: CFGToUDGConverter = CFGToUDGConverter()
    astAnalyzer: ASTDefUseAnalyzer = ASTDefUseAnalyzer()
    astAnalyzer.calleeInfos = calleeInfos
    converter.astAnalyzer = astAnalyzer
    defUseConverter: CFGAndUDGToDefUseCFG = CFGAndUDGToDefUseCFG()
    ddgCreator: DDGCreator = DDGCreator()

    #  start analysing
    result_cpgs: List[CPG] = list()
    successful_count = 0

    for i, file_name in enumerate(file2parse):
        print(f"{i + 1} / {len(file2parse)} -- {file_name}")
        # ddgCreator.clear()
        try:
            # 20230216 YXY 新增参数 file_name，否则生成出来的json里面的fileName为null
            cpgs: List[CPG] = fileParse(file_name, converter, defUseConverter, ddgCreator)
            result_cpgs.extend(cpgs)
            successful_count += 1
        except Exception as e:
            print(f"syntax error might appear in {file_name}")

    # output_file = output_dir + "result_yxy_" + str(uuid.uuid1()) + ".json"
    current_dir = "/".join(file_path.split("/")[:-1])  # slice文件夹的父目录
    output_file = current_dir + "/" + "cpg_result.json"  # cpg处理结果放到slice的父目录
    result_file = current_dir + "/" + "detect_result.json"  # 漏洞检测结果放到slice的父目录
    json_cpgs: List[Dict] = [cpg.toSerializedJson() for cpg in result_cpgs]
    json.dump(json_cpgs, open(output_file, 'w', encoding='utf-8'), indent=2)

    detect_url = "http://127.0.0.1:9702/vulDetect/detector"
    myParams = {"vul_type": 0, "json_path": output_file, "result_path": result_file, "vul_detect_id": vul_detect_id}
    res = requests.get(url=detect_url, params=myParams)

    return {'message': 'success'}  # 'content': json_cpgs


def test():
    db = pymysql.connect(
        host="rm-bp14kb8nr5hnq8kkkzo.mysql.rds.aliyuncs.com",
        port=3306,
        user='yxy',  # 在这里输入用户名
        password='CHANGE_ME',  # 在这里输入密码
        database='rissplat',
        charset='utf8mb4'
    )  # 连接数据库

    print(f'=====>>{db}')
    cursor = db.cursor()  # 创建游标对象
    sql = "SELECT * FROM rissplat.code_anal"  # sql语句
    update_sql = "UPDATE rissplat.vul_detect SET detectID = %s, detectName = %s, finalTime = CURRENT_TIMESTAMP, result = %s WHERE ID = %s;"
    cur_time = datetime.datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    value = ("test001", "TESTNAME", "", "1")
    try:
        # cursor.execute(sql)
        # results = cursor.fetchall()
        # for row in results:
        #     print(f'{row[0]}--{row[1]}--{row[2]}--{row[3]}')
        cursor.execute(update_sql, value)
        db.commit()
    except:
        print("Error: unable to fetch data")
    finally:
        cursor.close()
        db.close()

    # parts: List[str] = "/Users/yangxinye/Downloads/sard_test_cases".split(os.path.sep)
    # print(os.path.sep.join(parts[:-1]))
    # print("__MACOSX" in " E:/ForRISS/project_test\__MACOSX\project_test\src\main\java\._io.c")

# if __name__ == '__main__':
#     parser = _argparse()  # main这里引入命令行参数函数
#     print(parser.file)
#     print(parser.dir)
#     print(parser.output)
#
#     # 参数解析过程
#     if parser.file is None and parser.dir is None:
#         sys.stderr.write("please specify file or dir to parse")
#         exit(-1)
#     elif parser.file is not None and parser.dir is not None:
#         sys.stderr.write("please do not specify file and dir in the same time")
#         exit(-1)
#
#     potential_output_dir = "" # 默认解析结果存放的文件夹位置
#     file2parse: List[str] = list()
#     # 如果指定检测一个文件，那么默认解析结果存放在输入文件同一个文件夹下
#     if parser.file is not None:
#         parts: List[str] = parser.file.split(os.path.sep)
#         potential_output_dir = os.path.sep.join(parts[:-1])
#         file2parse.append(parser.file)
#     # 指定检测文件夹，那么解析结果存放在该文件夹下
#     elif parser.dir is not None:
#         potential_output_dir = parser.dir
#         show_files(potential_output_dir, file2parse)
#
#     if len(file2parse) == 0:
#         sys.stderr.write("the dir must at least contains one c file")
#         exit(-1)
#
#     output_dir = "/Users/yangxinye/Documents/研究生/科研/AST/"
#     # 没有设定解析结果存放位置的话就用默认值
#     # if parser.output is not None:
#     #     output_dir = parser.output
#     # else:
#     #     output_dir = potential_output_dir
#
#     # 加载callee信息
#     calleeInfs: Dict[str, Dict] = json.load(open(parser.calleeInfos, 'r', encoding='utf-8'))
#     calleeInfos: CalleeInfos = initialCalleeInfos(calleeInfs)
#
#     converter: CFGToUDGConverter = CFGToUDGConverter()
#     astAnalyzer: ASTDefUseAnalyzer = ASTDefUseAnalyzer()
#     astAnalyzer.calleeInfos = calleeInfos
#     converter.astAnalyzer = astAnalyzer
#     defUseConverter: CFGAndUDGToDefUseCFG = CFGAndUDGToDefUseCFG()
#     ddgCreator: DDGCreator = DDGCreator()
#
#     #  start analysing
#     result_cpgs: List[CPG] = list()
#     successful_count = 0
#
#     for i, file_name in enumerate(file2parse):
#         print(f"{i} / {len(file2parse)} -- {file_name}")
#         # ddgCreator.clear()
#         try:
#             cpgs: List[CPG] = fileParse(file_name, converter, defUseConverter, ddgCreator)
#             result_cpgs.extend(cpgs)
#             successful_count += 1
#         except Exception as e:
#             print(f"syntax error might appear in {file_name}")
#
#     output_file = output_dir + "result.json"
#     json_cpgs: List[Dict] = [cpg.toSerializedJson() for cpg in result_cpgs]
#     json.dump(json_cpgs, open(output_file, 'w', encoding='utf-8'), indent=2)
