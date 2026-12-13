package dao;

import com.alibaba.fastjson2.JSONObject;

import entity.Log_login;
import entity.User;

public interface UserDao {

	//WEB登录
	public User toLogin(String phonenum);
	//根据IP判断近期登录失败次数是否超限
	public int canLogin(String phonenum, String IP);
	//写入登录日志
	public void loginlog(Log_login login);
	//获取所有用户信息
	public JSONObject LoadAllUsers( JSONObject Config );
	//获取所有org信息
	public JSONObject LoadAllOrgs( JSONObject Config );
	//新增单个用户
	public JSONObject AddAnAccount( JSONObject Config );
	//调整账号sysAva
	public JSONObject AdjustAccountAva( JSONObject Config );
	
}
