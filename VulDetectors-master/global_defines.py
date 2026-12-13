import random
import torch

random.seed(2)

vul_types = [
    "buffer overflow",
    "incorrect calculation",
    "memory leak",
    "path traversal"
]

cur_vul_type_idx = 0  # 目前处理的漏洞类型，值为0-3
vul_type = vul_types[cur_vul_type_idx]
# cur_dir = "D:/projects/python/vul detect/VulDetectors"
# cur_dir = "/Users/yangxinye/Documents/yanjiusheng/keyan/VulDetectors-master"
cur_dir = "C:\\VulDetectors-master"

sparsity_value = 0.5
# if torch.cuda.is_available():
#     device = 'cuda'
# elif getattr(torch.backends, 'mps', None) is not None and torch.backends.mps.is_available():
#     device = 'mps'
# else:
#     device = 'cpu'
# device = 'cuda' if torch.cuda.is_available() else 'cpu'
# device = torch.device("mps")  # 使用Apple GPU
device = 'cpu'
num_classes = 2


# 传入的每个sample应为Tuple[int, List[Data], torch.LongTensor]
def get_dataloader(positive_samples, negative_samples, batch_size: int):
    all_samples = positive_samples + negative_samples

    random.shuffle(all_samples)

    num_batch = len(all_samples) // batch_size
    if len(all_samples) % batch_size != 0:
        num_batch += 1

    for i in range(num_batch):
        start_idx = i * batch_size
        end_idx = min((i + 1) * batch_size, len(all_samples))

        yield all_samples[start_idx: end_idx]

# YXY 预测用 不打乱
def get_dataloader_test(test_samples, batch_size: int):
    num_batch = len(test_samples) // batch_size
    if len(test_samples) % batch_size != 0:
        num_batch += 1

    for i in range(num_batch):
        start_idx = i * batch_size
        end_idx = min((i + 1) * batch_size, len(test_samples))

        yield test_samples[start_idx: end_idx]
