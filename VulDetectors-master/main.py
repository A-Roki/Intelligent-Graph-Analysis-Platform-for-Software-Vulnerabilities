import sys
import os
sys.path.append(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

from fastapi import FastAPI
import uvicorn
from detectors.Reveal.train import detectApp
from fastapi.middleware.cors import CORSMiddleware

app = FastAPI(
    title='杨昕业的FastAPI',
    description='我的漏洞检测程序',
    version='1.0.0',
    docs_url='/docs'

)
# 解决跨域问题
origins = ["*"]
app.add_middleware(
    CORSMiddleware,
    allow_origins=origins,  # 允许访问的源
    allow_credentials=True,  # 支持 cookie
    allow_methods=["*"],  # 允许使用的请求方法
    allow_headers=["*"]  # 允许携带的 Headers
)

app.include_router(detectApp, prefix='/vulDetect', tags=['漏洞检测'])

if __name__ == '__main__':
    uvicorn.run('main:app', host='0.0.0.0', port=9702, reload=True, debug=True, workers=1)