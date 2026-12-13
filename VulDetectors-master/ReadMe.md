Implementations of deep learning based vulnerability detectors

# I.Vulnerability Detectors

## 1.1.Introduction

We implement 4 vulnerability detectors: [DeepWuKong](https://github.com/jumormt/DeepWukong), [Reveal](https://github.com/VulDetProject/ReVeal), [IVDetect](https://github.com/vulnerabilitydetection/VulnerabilityDetectionResearch), [Devign](https://github.com/saikat107/Devign). Among them, DeepWuKong is a slice-level detector like SySeVR and VulDeePecker, the other three detectors are all function-level detectors.

The dir of our projects is

```
├─datasets
│  ├─buffer overflow
│  │  ├─function
│  │  └─slice
│  ├─incorrect calculation
│  │  ├─function
│  │  └─slice
│  ├─memory leak
│  │  ├─function
│  │  └─slice
│  └─path traversal
│      ├─function
│      └─slice
├─detectors
│  ├─DeepWuKong
│  |
│  ├─Devign
│  │  
│  ├─IVDetect
│  │  
│  ├─Reveal
│    
│  
├─imgs
├─models
   ├─buffer overflow
   │  ├─model
   │  └─word
   ├─incorrect calculation
   │  ├─model
   │  └─word
   ├─memory leak
   │  ├─model
   │  └─word
   └─path traversal
       ├─model
       └─word
```


## 1.2.Pipeline

In our research, we aim at explaining the detectors to locate vulnerability line, but in original implementations:

- DeepWuKong and Devign utilize conv-pool in their models. The conv-pool module is not easy to explain by GNN-LRP, thereby we replace the conv-pool module with only-pool module, to directly aggregate all embedding vectors of nodes to graph vector.

    * For DeepWuKong, after GCN layer, we add a global max mean pool layer.
    
    * For Devign, after GGNN layer, we add a global max layer.
    
- Reveal and Devign use GNN to directly process composite code graph(AST, CFG, CDG, DDG, NCS). However, in this way, the embedding vector of each statements(CFG node) is dependent with other statements. We made some modifications to make embedding vectors of each statement independent.

    * For Reveal and Devign, we first treat each statements as a graph(AST for Reveal, AST + NCS for Devign)
    
    * We first use GGNN + pool layer to embed each statement into vector, then use the same GGNN + pool layer to embed whole code graph(CFG, CDG, DDG).
    
    * For Devign, when constructing NCS edge, we only consider terminal AST nodes within same statements, we ignore NCS edge connecting AST terminal nodes belonging to two statements.

- For DeepWuKong, it originally use Doc2Vec to generate node embedding, we replace it by using mean vector of Word2Vec
    
The information of 4 detectors are listed as follow:

| Detector | Graph | node embedding | model composition | level
| ---- | ---- | ---- | ---- | ---- |
| DeepWuKong | CDG + DDG |  Word2Vec | GCN + max mean pool + MLP | slice |
| Reveal | AST + CFG + CDG + DDG |  Word2Vec + node type for single node, GGNN + pool for CFG node | GGNN + add pool + MLP | function |
| IVDetect | AST + CDG + DDG |  multiple embedding(TreeLSTM, Bi-GRU...)  | GCN + max pool + MLP | function |
| Devign | AST + NCS + CFG + DDG | same as Reveal | GGNN + max pool | function |


Given the example illustrated in Devign paper:

![example](imgs/example.jpg)

In our pipeline:

- For Devign, we remove NCS edge `b -> short`, `a=32767 -> b`, `0 -> a` and `b -> a`

- For Devign and Reveal, we first use GGNN + pool layer to generate node embedding for each CFG node(`short add(short b)`, `short a=32767` ...) by aggregating the node info of AST nodes within each CFG node


## 1.3.Code

In our GNN implementations, we define `def arguments_read(self, *args, **kwargs):` function and `forward` is written like `def forward(self, *args, **kwargs):`, in this part we follow [DIG](https://github.com/divelab/DIG/blob/dig-stable/dig/xgraph/models/models.py) because it would be easier for DIG to explain results of GNN.

Environment configuration could refer to configs of [DIG](https://github.com/divelab/DIG/blob/main/dig/xgraph/GradCAM/install.bash), here we use pytorch 1.7.0 instead of 1.6.0, we did not use rdkit. Othe used package include:

- gensim 3.8.3

- [pytorch-tree-lstm](https://github.com/unbounce/pytorch-tree-lstm/)(for IVDetect)

In preprocessing pipeline, we use CppCodeAnalyzer instead of Joern, because we found some bugs in syntactic analysis module of Joern, which makes Joern producing wrong AST, CFG ... 

For other package, if you use IVDetect, please follow our [guidance](https://github.com/for-just-we/CppCodeAnalyzer/releases/tag/v1.0) to install `CppCodeAnalyzer` package, also, do not forget to install python3-antlr4-runtime 4.9.2 (It is better to use 4.9.2, bugs might appear when using higher version).

## 1.4.Dataset

We used [Juliet Test Suites](https://samate.nist.gov/SARD/test-suites/112), checking following vulnerability type(incomplete)

| Vulnerability Type | CWE-ID | child CWE-ID |
| ---- | ---- | ---- |
| buffer overflow | 119, 125, 787 | 121, 122, 123, 124, 126, 127 |
| incorrect calculation | 682 | 190, 191, 369 |
| memory leak | 664 | 400, 401, 773, 789 |
| path traversal | 22 | 23, 36 |

We use [CppCodeAnalyzer](https://github.com/for-just-we/CppCodeAnalyzer) to extract code graph, after extracting graph, we de-duplicate the samples according to the hash value of node contents.

Statistical information of extracted functions and slices are listed as follow:

| Vulnerability Type | number of functions | number of vulnerable functions after deduplicate | number of normal functions after deduplicate | number of slices | number of vulnerable slices after deduplicate | number of normal slices after deduplicate |
| ---- | ---- | ---- | ---- | ---- | ---- | ---- |
| buffer overflow | 50586 | 9661 | 23918 | 149191 | 18596 | 34523 |
| incorrect calculation | 22838 | 3720 | 11433 | 44054 | 8695 | 20287 |
| memory leak | 13222 | 1056 | 7546 | 32776 | 4475 | 14401 |
| path traversal | 12130 | 2280 | 1706 | 38430 | 110 | 2794 |

The number of vulnerable slices are two small so we did not apply DeepWuKong on path traversal. 

Our processed json format dataset is in datasets.zip, you simply need to unzip it in root dir of the project.

## 1.5.Result

The experiment results are listed as follow:

| DeepWuKong | buffer overflow | incorrect calculation | memory leak |  
| ---- | ---- | ---- | ---- |
| Accuracy | 0.947 | 0.998 | 0.979 |  
| Precision | 0.915 | 0.966 | 0.921 | 
| Recall | 0.937 | 0.994 | 0.996 | 
| F1 | 0.926 | 0.980 | 0.957 | 
| FNR | 0.063 | 0.006 | 0.004 | 
| FPR | 0.047 | 0.015 | 0.026 | 


| Reveal | buffer overflow | incorrect calculation | memory leak | path traversal |  
| ---- | ---- | ---- | ---- | ---- | 
| Accuracy | 0.979 | 0.994 | 0.983 | 1 |
| Precision | 0.942 | 0.976 | 0.876 | 1 |
| Recall | 0.990 | 1 | 1 | 1 | 
| F1 | 0.965 | 0.988 | 0.934 | 1 |
| FNR | 0.010 | 0 | 0 | 0 |
| FPR | 0.025 | 0.008 | 0.0020 | 0 |


| IVDetect | buffer overflow | incorrect calculation | memory leak | path traversal |  
| ---- | ---- | ---- | ---- | ---- | 
| Accuracy | 0.988 | 0.997 | 0.991 | 0.987 |
| Precision | 0.977 | 0.987 | 0.945 | 1 |
| Recall | 0.981 | 1 | 0.981 | 0.978 |
| F1 | 0.979 | 0.993 | 0.963 | 0.989 |
| FNR | 0.019 | 0 | 0.019 | 0.022 |
| FPR | 0.009 | 0.004 | 0.008 | 0 |


| Devign | buffer overflow | incorrect calculation | memory leak | path traversal |  
| ---- | ---- | ---- | ---- | ---- | 
| Accuracy | 0.972 | 0.994 | 0.986 | 1 |
| Precision | 0.914 | 0.976 | 0.898 | 1 |
| Recall | 0.997 | 1 | 1 | 1 |
| F1 | 0.954 | 0.988 | 0.946 | 1 |
| FNR | 0.003 | 0 | 0 | 0 |
| FPR | 0.038 | 0.008 | 0.016 | 0 |


From the result, we observe that there are no significant difference between the results of those detectors (LR: vulnerability line recall rate)




# II.VulExplainer

We put the code of vulexplainer here, this paper is follow DeepWuKong, in original paper:

- We use the same dataset as in DeepWuKong(Apart from the 2 real-world datasets), here we did not consider CWE-78 because the number of samples belonging to this type is too small.

- For 3 function-level detectors, we use [Joern](https://github.com/octopus-platform/joern) tool, when parsing code, we write complex python scripts which are hard to read for other people. Moreover, ther are many error nodes in the CPG generated from Joern(The detail could be seen in [CppCodeAnalyzer repo](https://github.com/for-just-we/CppCodeAnalyzer#our-motivations)). After we complete the work of CppCodeAnalyzer, we reimplement VulExplainer on top of CppCodeAnalyzer, and the dataset we use here is different from the paper, as is for experimental results.

- For slice-level detector DeepWuKong, we follow the authors to first compile source codes into LLVM IRs and then use [SVF](https://github.com/SVF-tools/SVF) to parse ICFG and VFG for IR then map them into source code level. Based on ICFG and VFG, we could get control- and data-dependence for source code.


However, in this project:

- We replace SVF with CppCodeAnalyzer to parse PDG for source code, it's hard to compute ICFG on source code level considering different kinds of functions(constructors, destructors...), so we only implement simple interprocedural analysis following SySeVR. Which makes our interprocedural analysis less precise than original DeepWuKong(We did not consider global variables here so we may lose some data-dependence related to global variables compared with that parsed with SVF), so the experimental results for VulExplainer in DeepWuKong is less promising than our original paper.

- Codes of VulExplainer have been reimplemented, with CppCodeAnalyzer, we do not need to write so much non-understandable code.


Here we only consider code snipets with more than 10 lines of code and also could be correctly identified vulnerable code, Results of VulExplainer are as follow:

| LR for DeepWuKong | 3 | 4 | 5 | 6 | 7 |
| ---- | ---- | ---- | ---- | ---- | ---- |
| buffer overflow | 0.894 | 0.838 | 0.824 | 0.799 | 0.809 |
| incorrect calculation | 0.910 | 0.956 | 0.969 | 0.982 | 0.987 |
| memory leak | 0.787 | 0.798 | 0.798 | 0.793 | 0.798 |



| LR for Reveal | 3 | 4 | 5 | 6 | 7 |
| ---- | ---- | ---- | ---- | ---- | ---- |
| buffer overflow | 0.956 | 0.940 | 0.910 | 0.913 | 0.921 |
| incorrect calculation | 0.939 | 0.939 | 0.939 | 0.939 | 0.939 |
| memory leak | 0.911 | 0.911 | 0.911 | 0.911 | 0.911 |
| path traversal | 1 | 1 | 1 | 1 | 1 |


| LR for IVDetect | 3 | 4 | 5 | 6 | 7 |
| ---- | ---- | ---- | ---- | ---- | ---- |
| buffer overflow | 0.926 | 0.930 | 0.931 | 0.926 | 0.926 |
| incorrect calculation | 0.885 | 0.905 | 0.912 | 0.905 | 0.912 |
| memory leak | 0.807 | 0.818 | 0.818 | 0.830 | 0.830 |
| path traversal | 0.885 | 0.889 | 0.889 | 0.889 | 0.889 |

| LR for Devign | 3 | 4 | 5 | 6 | 7 |
| ---- | ---- | ---- | ---- | ---- | ---- |
| buffer overflow | 0.964 | 0.971 | 0.974 | 0.973 | 0.971 |
| incorrect calculation | 1 | 0.993 | 1 | 1 | 0.986 |
| memory leak | 0.944 | 0.967 | 0.967 | 0.933 | 0.978 |
| path traversal | 1 | 1 | 1 | 1 | 1 |
  
We can observe that the result in memory leak type is clearly lower than that on other 3 types of vulnerability. We believe that this is because of this kinds of vulnerability is hard to model by data- & control- dependence. For example:

- missing `free` after `malloc` or `fclose` after `fopen`.

-  For loop, it's hard for us to find a rule to describe this, we only identify potential sink points in the loop and try to backward traverse on control-dependence graph. However, we still miss some points, given following example.

```cpp
void CWE400_Resource_Exhaustion__rand_for_loop_16_bad()
{
    int count;
    /* Initialize count */
    count = -1;
    while(1)
    {
        /* POTENTIAL FLAW: Set count to a random value */
        count = RAND32();
        break;
    }
    while(1)
    {
        {
            size_t i = 0;
            /* POTENTIAL FLAW: For loop using count as the loop variant and no validation */
            for (i = 0; i < (size_t)count; i++)
            {
                printLine("Hello");
            }
        }
        break;
    }
}
```

the flow path is `count = RAND32(); -> i < (size_t)count`




# III.References

> [[1] Xiao Cheng, Haoyu Wang, Jiayi Hua, Guoai Xu, and Yulei Sui. 2021. DeepWukong: Statically Detecting Software Vulnerabilities Using Deep Graph Neural Network. ACM Trans. Softw. Eng. Methodol. 30, 3, Article 38 (July 2021), 33 pages. https://doi.org/10.1145/3436877](https://dl.acm.org/doi/10.1145/3436877)

> [[2] S. Chakraborty, R. Krishna, Y. Ding and B. Ray, "Deep Learning based Vulnerability Detection: Are We There Yet," in IEEE Transactions on Software Engineering, doi: 10.1109/TSE.2021.3087402.](https://ieeexplore.ieee.org/abstract/document/9448435)

> [[3] Yi Li, Shaohua Wang, and Tien N. Nguyen. 2021. Vulnerability detection with fine-grained interpretations. In Proceedings of the 29th ACM Joint Meeting on European Software Engineering Conference and Symposium on the Foundations of Software Engineering (ESEC/FSE 2021). Association for Computing Machinery, New York, NY, USA, 292–303. https://doi.org/10.1145/3468264.3468597](https://dl.acm.org/doi/10.1145/3468264.3468597)

> [[4] Yaqin Zhou, Shangqing Liu, Jingkai Siow, Xiaoning Du, and Yang Liu. 2019. Devign: effective vulnerability identification by learning comprehensive program semantics via graph neural networks. Proceedings of the 33rd International Conference on Neural Information Processing Systems. Curran Associates Inc., Red Hook, NY, USA, Article 915, 10197–10207.](https://dl.acm.org/doi/10.5555/3454287.3455202)


# IV.Citations

DeepWuKong
```
@article{10.1145/3436877,
    author = {Cheng, Xiao and Wang, Haoyu and Hua, Jiayi and Xu, Guoai and Sui, Yulei},
    title = {DeepWukong: Statically Detecting Software Vulnerabilities Using Deep Graph Neural Network},
    year = {2021},
    issue_date = {July 2021},
    publisher = {Association for Computing Machinery},
    address = {New York, NY, USA},
    volume = {30},
    number = {3},
    issn = {1049-331X},
    url = {https://doi.org/10.1145/3436877},
    doi = {10.1145/3436877},
    journal = {ACM Trans. Softw. Eng. Methodol.},
    month = {apr},
    articleno = {38},
    numpages = {33},
    keywords = {graph embedding, vulnerabilities, Static analysis}
}
```

Reveal

```
@article{9448435,
  author={Chakraborty, Saikat and Krishna, Rahul and Ding, Yangruibo and Ray, Baishakhi},
  journal={IEEE Transactions on Software Engineering}, 
  title={Deep Learning based Vulnerability Detection: Are We There Yet}, 
  year={2021},
  volume={},
  number={},
  pages={1-1},
  doi={10.1109/TSE.2021.3087402}
  }
```

IVDetect

```
@inproceedings{10.1145/3468264.3468597,
    author = {Li, Yi and Wang, Shaohua and Nguyen, Tien N.},
    title = {Vulnerability Detection with Fine-Grained Interpretations},
    year = {2021},
    isbn = {9781450385626},
    publisher = {Association for Computing Machinery},
    address = {New York, NY, USA},
    url = {https://doi.org/10.1145/3468264.3468597},
    doi = {10.1145/3468264.3468597},
    booktitle = {Proceedings of the 29th ACM Joint Meeting on European Software Engineering Conference and Symposium on the Foundations of Software Engineering},
    pages = {292–303},
    numpages = {12},
    keywords = {Interpretable AI, Vulnerability Detection, Deep Learning, Explainable AI (XAI), Intelligence Assistant},
    location = {Athens, Greece},
    series = {ESEC/FSE 2021}
}
```


Devign

```
@inproceedings{zhou2019devign,
  title={Devign: Effective vulnerability identification by learning comprehensive program semantics via graph neural networks},
  author={Zhou, Yaqin and Liu, Shangqing and Siow, Jingkai and Du, Xiaoning and Liu, Yang},
  booktitle={Advances in Neural Information Processing Systems},
  pages={10197--10207},
  year={2019}
}
```

