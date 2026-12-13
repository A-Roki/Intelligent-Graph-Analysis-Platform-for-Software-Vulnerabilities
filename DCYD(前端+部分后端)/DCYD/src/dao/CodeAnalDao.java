package dao;

import com.alibaba.fastjson2.JSONObject;

public interface CodeAnalDao {
	
	//上传代码并调用代码分析
	public JSONObject CodeAnal( JSONObject codeInfo );
	//获取所有代码分析单概要
	public JSONObject LoadAllCodeAnals( JSONObject Config );
	//根据codeID获取代码分析单详情
	public JSONObject LoadACodeAnals( JSONObject Config );
	//根据codeID置ava = -1
	public JSONObject DeleteCodeAnals( JSONObject Config );
	//上传代码并调用漏洞检测
	public JSONObject CodeDetect( JSONObject codeInfo );
	//获取所有漏洞检测单概要
	public JSONObject LoadAllCodeDetect( JSONObject Config );
	//根据codeID获取漏洞检测单详情
	public JSONObject LoadACodeDetect( JSONObject Config );
	//根据codeID置ava = -1
	public JSONObject DeleteCodeDetect( JSONObject Config );
	//代码检测LLM
	public JSONObject CodeVulDetect( JSONObject codeInfo );
	//获取所有漏洞检测单概要LLM
	public JSONObject LoadAllCodeVulDetect( JSONObject Config );
	//根据codeID获取漏洞检测单详情LLM
	public JSONObject LoadACodeVulDetect( JSONObject Config );
	//根据codeID置ava = -1 LLM
	public JSONObject DeleteCodeVulDetect( JSONObject Config );
}
