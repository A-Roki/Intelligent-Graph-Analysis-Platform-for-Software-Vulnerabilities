package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;

import entity.GeneralGetUtil;
import entity.Log_general;
import entity.Log_login;
import entity.User;
import util.DBUtil;

public class UserDaoImpl implements UserDao{
	
	private static Logger log = LogManager.getLogger(UserDaoImpl.class);

	public JSONObject AdjustAccountAva( JSONObject Config ) {

		String SQL_UPDATE = "UPDATE rissplat.login SET sysAva = ? WHERE sysID = ?;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();

		try {
			
			if( GeneralGetUtil.getsysType(Config.getString("sysID"), conn) == 100)
			{
				PreparedStatement prep = conn.prepareStatement(SQL_UPDATE);
				prep.setInt(1, Config.getIntValue("activeflag"));
				prep.setString(2, Config.getString("targetID"));
				prep.executeUpdate();

				GeneralGetUtil.generallog(new Log_general(Config.getString("sysID"), Config.getString("targetID"), Config.getString("activeFlag"), 102, 1,  Config.getString("IP")), conn);

				Result.put("ResultCode", "SUCCESS");
			}
			else
			{
				GeneralGetUtil.generallog(new Log_general(Config.getString("sysID"), Config.getString("targetID"), Config.getString("activeFlag"), 102, -1,  Config.getString("IP")), conn);

				Result.put("data", null);
				Result.put("ResultCode", "DENIED");
			}

		} catch (SQLException e) {
			GeneralGetUtil.generallog(new Log_general(Config.getString("sysID"), Config.getString("targetID"), Config.getString("activeFlag"), 102, 0,  Config.getString("IP")), conn);

			log.error("[AdjustAccountAva] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	}
	
	public JSONObject AddAnAccount( JSONObject Config ) {

		String SQL_repeat = "SELECT sysPhone FROM rissplat.login WHERE sysPhone = ?;";
		String SQL_ADD = "INSERT INTO rissplat.login (sysID, pwd, sysPhone, sysType, sysName, LinkedOrg1, sysDept) VALUES (?,?,?,?,?,?,?);";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();

		try {
			
			if( GeneralGetUtil.getsysType(Config.getString("sysID"), conn) == 100)
			{
				String sysPhone = Config.getString("addTEL");
				PreparedStatement prep = conn.prepareStatement(SQL_repeat);
				prep.setString(1, sysPhone);
				ResultSet rs = prep.executeQuery();
				if(rs.next())
				{
					GeneralGetUtil.generallog(new Log_general(Config.getString("sysID"), sysPhone, null, 101, 2,  Config.getString("IP")), conn);
					Result.put("ResultCode", "REPEAT");
				}
				else
				{
					prep = conn.prepareStatement(SQL_ADD);
					prep.setString(1, UUID.randomUUID().toString());
					prep.setString(2, GeneralGetUtil.stringToMD5( sysPhone.substring( sysPhone.length() - 4 ) + "RISS" ) );
					prep.setString(3, sysPhone);
					prep.setInt(4, Config.getIntValue("addType"));
					prep.setString(5, Config.getString("addName"));
					prep.setInt(6, Config.getIntValue("addAccountBranch"));
					prep.setString(7, Config.getString("addDept"));
					prep.executeUpdate();

					GeneralGetUtil.generallog(new Log_general(Config.getString("sysID"), sysPhone, null, 101, 1,  Config.getString("IP")), conn);

					Result.put("ResultCode", "SUCCESS");
				}
			}
			else
			{
				GeneralGetUtil.generallog(new Log_general(Config.getString("sysID"), Config.getString("addTEL"), null, 101, -1,  Config.getString("IP")), conn);

				Result.put("data", null);
				Result.put("ResultCode", "DENIED");
			}

		} catch (SQLException e) {
			GeneralGetUtil.generallog(new Log_general(Config.getString("sysID"), Config.getString("addTEL"), null, 101, 0,  Config.getString("IP")), conn);

			log.error("[LoadAllUsers] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	}
	
	public JSONObject LoadAllOrgs( JSONObject Config ) {
		
		String orgTypeLimit = "";
		if(Config.containsKey("orgType"))
		{
			orgTypeLimit = " AND orgType = " + Config.getString("orgType") + " ";
		}
		String SQL_Load = "SELECT orgID, orgName, orgShortName, orgType FROM rissplat.org WHERE orgAva = 1 " + orgTypeLimit + " ORDER BY sortNum;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();
		JSONArray Orgs = new JSONArray();

		try {

			PreparedStatement prep = null;
			ResultSet rs;
			prep = conn.prepareStatement(SQL_Load);
			rs = prep.executeQuery();

			while (rs.next()) {
				JSONObject Details = new JSONObject();
				Details.put("orgID", rs.getInt("orgID"));
				Details.put("orgName", rs.getString("orgName"));
				Details.put("orgShortName", rs.getString("orgShortName"));
				Details.put("orgType", rs.getInt("orgType"));
				Orgs.add(Details);
			}
			Result.put("Orgs", Orgs);
			Result.put("ResultCode", "SUCCESS");
		

		} catch (SQLException e) {
			log.error("[LoadAllOrgs] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	}
	
	public JSONObject LoadAllUsers( JSONObject Config ) {

		String SQL_Load = "SELECT sysID, sysPhone, sysType, sysName, o.orgName, sysDept, sysAva FROM rissplat.login l, rissplat.org o WHERE l.LinkedOrg1 = o.orgID ORDER BY l.regTime;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();
		JSONArray Users = new JSONArray();

		try {
			
			if( GeneralGetUtil.getsysType(Config.getString("sysID"), conn) == 100)
			{
				PreparedStatement prep = null;
				ResultSet rs;
				prep = conn.prepareStatement(SQL_Load);
				rs = prep.executeQuery();

				while (rs.next()) {
					JSONObject Details = new JSONObject();
					Details.put("sysID", rs.getString("sysID"));
					Details.put("sysPhone", rs.getString("sysPhone"));
					
					int sysType =  rs.getInt("sysType");
					if(sysType == 100)
					{
						Details.put("sysType", "管理员");
					}
					else if(sysType == 200)
					{
						Details.put("sysType", "教师");
					}
					else if(sysType == 300)
					{
						Details.put("sysType", "学生");
					}
					else if(sysType == 800)
					{
						Details.put("sysType", "企业");
					}
					else
					{
						Details.put("sysType", "其他");
					}
					
					Details.put("sysName", rs.getString("sysName"));
					Details.put("orgName", rs.getString("orgName"));
					Details.put("sysDept", rs.getString("sysDept"));
					Details.put("sysAva", rs.getInt("sysAva"));
					Users.add(Details);
				}
				Result.put("data", Users);
				Result.put("ResultCode", "SUCCESS");
			}
			else
			{
				Result.put("data", null);
				Result.put("ResultCode", "DENIED");
			}

		} catch (SQLException e) {
			log.error("[LoadAllUsers] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	}
	
	public User toLogin(String phonenum) {
		Connection conn = DBUtil.getConnection();
		String SQL_Login = "SELECT * FROM rissplat.login WHERE sysPhone = ? AND sysAva = 1";
		User u = null;
		try {
			PreparedStatement prep = conn.prepareStatement(SQL_Login);
			prep.setString(1, phonenum);
			ResultSet rs = prep.executeQuery();
			while (rs.next()) {
				u = new User();
				u.setSysID(rs.getString("sysID"));
				u.setPwd(rs.getString("pwd"));
				u.setSysType(rs.getInt("sysType"));
				u.setSysName(rs.getString("sysName"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return u;
	}
	
	public int canLogin(String phonenum, String IP) {
		Calendar calfrom = Calendar.getInstance();

		int monthfrom = calfrom.get(Calendar.MONTH) + 1;
		int yearfrom = calfrom.get(Calendar.YEAR);
		int dayfrom = calfrom.get(Calendar.DATE);

		int count = 0;

		Connection conn = DBUtil.getConnection();
		String SQL = "SELECT COUNT(*) FROM rissplat.log_login WHERE sysPhone = ? AND (success = 0 or success = -1) AND logTime > DATE_ADD('"
				+ yearfrom + "/" + monthfrom + "/" + dayfrom + "', INTERVAL -1 SECOND)" + "AND logTime < DATE_ADD('"
				+ yearfrom + "/" + monthfrom + "/" + dayfrom + "', INTERVAL 1 DAY);";
		try {
			PreparedStatement prep = conn.prepareStatement(SQL);
			prep.setString(1, phonenum);
			ResultSet rs = prep.executeQuery();
			while (rs.next()) {
				count = rs.getInt("count(*)");
			}

			if (count >= 5) {
				GeneralGetUtil.generallog(new Log_general(phonenum, "", "[登录次数超限] " + count, 999, 999, IP), conn);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return count;
	}
	
	public void loginlog(Log_login login) {
		Connection conn = DBUtil.getConnection();
		String SQL = "INSERT INTO rissplat.log_login (sysID, sysName, logTime, logIP, sysPhone, log_type, success)"
				+ " VALUES(?,?,?,?,?,?,?)";
		try {
			PreparedStatement prep = conn.prepareStatement(SQL);
			prep.setString(1, login.getSysID());
			prep.setString(2, login.getSysName());
			prep.setTimestamp(3, new Timestamp(new Date().getTime()));
			prep.setString(4, login.getLogIP());
			prep.setString(5, login.getSysPhone());
			prep.setInt(6, login.getLog_type());
			prep.setInt(7, login.getSuccess());

			prep.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
	}

}
