package dao;

import com.alibaba.fastjson2.JSONObject;

public interface VulDataDao {

	//获取所有楼栋数据
	public JSONObject loadAllVulGithubData(JSONObject Config);
	
}
