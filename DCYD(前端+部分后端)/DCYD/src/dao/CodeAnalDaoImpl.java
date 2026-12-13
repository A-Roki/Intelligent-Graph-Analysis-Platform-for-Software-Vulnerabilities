package dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONArray;

import entity.GeneralGetUtil;
import entity.Log_general;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import util.DBUtil;

public class CodeAnalDaoImpl implements CodeAnalDao{
	
	private static Logger log = LogManager.getLogger(CodeAnalDaoImpl.class);
	
	
	public JSONObject DeleteCodeVulDetect( JSONObject Config )
	{
		String SQL_Delete = "UPDATE rissplat.vul_llm SET ava = -1 WHERE ava = 1 AND llmID = ?;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();

		try {
			PreparedStatement prep = null;
			//int sysType = GeneralGetUtil.getsysType(Config.getString("sysID"), conn);
			//if (sysType == 66 && orgID == 0) {
			//	prep = conn.prepareStatement(SQL_Media_All);
			//} else {
				prep = conn.prepareStatement(SQL_Delete);
//				if (sysType != 66) {
//					orgID = GeneralGetUtil.getLinkedOrg1(sysID, conn);
//				}
				prep.setString(1, Config.getString("codeID"));
			//
			prep.executeUpdate();

			Result.put("ResultCode", "SUCCESS");

		} catch (SQLException e) {
			log.error("[DeleteCodeVulDetect] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	}
	public JSONObject DeleteCodeDetect( JSONObject Config )
	{
		String SQL_Delete = "UPDATE rissplat.vul_detect SET ava = -1 WHERE ava = 1 AND detectID = ?;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();

		try {
			PreparedStatement prep = null;
			//int sysType = GeneralGetUtil.getsysType(Config.getString("sysID"), conn);
			//if (sysType == 66 && orgID == 0) {
			//	prep = conn.prepareStatement(SQL_Media_All);
			//} else {
				prep = conn.prepareStatement(SQL_Delete);
//				if (sysType != 66) {
//					orgID = GeneralGetUtil.getLinkedOrg1(sysID, conn);
//				}
				prep.setString(1, Config.getString("codeID"));
			//
			prep.executeUpdate();

			Result.put("ResultCode", "SUCCESS");

		} catch (SQLException e) {
			log.error("[DeleteCodeDetect] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	}
	
	public JSONObject DeleteCodeAnals( JSONObject Config )
	{
		String SQL_Delete = "UPDATE rissplat.code_anal SET ava = -1 WHERE ava = 1 AND codeID = ?;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();

		try {
			PreparedStatement prep = null;
			//int sysType = GeneralGetUtil.getsysType(Config.getString("sysID"), conn);
			//if (sysType == 66 && orgID == 0) {
			//	prep = conn.prepareStatement(SQL_Media_All);
			//} else {
				prep = conn.prepareStatement(SQL_Delete);
//				if (sysType != 66) {
//					orgID = GeneralGetUtil.getLinkedOrg1(sysID, conn);
//				}
				prep.setString(1, Config.getString("codeID"));
			//
			prep.executeUpdate();

			Result.put("ResultCode", "SUCCESS");

		} catch (SQLException e) {
			log.error("[DeleteCodeAnals] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	}
	
	public JSONObject LoadACodeVulDetect( JSONObject Config )
	{
		String SQL_Load = "SELECT fileName, uploadSrc, addTime, result, state FROM rissplat.vul_llm WHERE ava = 1 AND fromID = ? AND llmID = ?;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();

		try {
			PreparedStatement prep = null;
			ResultSet rs;
			//int sysType = GeneralGetUtil.getsysType(Config.getString("sysID"), conn);
			//if (sysType == 66 && orgID == 0) {
			//	prep = conn.prepareStatement(SQL_Media_All);
			//} else {
				prep = conn.prepareStatement(SQL_Load);
//				if (sysType != 66) {
//					orgID = GeneralGetUtil.getLinkedOrg1(sysID, conn);
//				}
				prep.setString(1, Config.getString("sysID"));
				prep.setString(2, Config.getString("codeID"));
			//
			rs = prep.executeQuery();

			while (rs.next()) {
				JSONObject Details = new JSONObject();
				Details.put("codeName", rs.getString("fileName"));
				//Details.put("finalSrc", rs.getString("finalSrc"));
				
				if(rs.getString("result")!=null && rs.getString("result")!="")
				{
					Details.put("result", JSONObject.parseObject(rs.getString("result")));
				}
				Details.put("state", rs.getInt("state"));
				
				String uploadSrc = rs.getString("uploadSrc");
				Details.put("fileSuffix", uploadSrc.substring(uploadSrc.lastIndexOf(".")+1).toUpperCase());
				
				if (rs.getTimestamp("addTime") != null) {
					String Time = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(rs.getTimestamp("addTime"));
					Details.put("addTime", Time);
				} else {
					Details.put("addTime", "未知");
				}
				
				Result.put("codeInfo", Details);
			}
			Result.put("ResultCode", "SUCCESS");

		} catch (SQLException e) {
			log.error("[LoadACodeVulDetect] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	
	}
	
	public JSONObject LoadACodeDetect( JSONObject Config )
	{
		String SQL_Load = "SELECT detectName, uploadSrc, finalSrc, addTime, result, state FROM rissplat.vul_detect WHERE ava = 1 AND fromID = ? AND detectID = ?;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();

		try {
			PreparedStatement prep = null;
			ResultSet rs;
			//int sysType = GeneralGetUtil.getsysType(Config.getString("sysID"), conn);
			//if (sysType == 66 && orgID == 0) {
			//	prep = conn.prepareStatement(SQL_Media_All);
			//} else {
				prep = conn.prepareStatement(SQL_Load);
//				if (sysType != 66) {
//					orgID = GeneralGetUtil.getLinkedOrg1(sysID, conn);
//				}
				prep.setString(1, Config.getString("sysID"));
				prep.setString(2, Config.getString("codeID"));
			//
			rs = prep.executeQuery();

			while (rs.next()) {
				JSONObject Details = new JSONObject();
				Details.put("codeName", rs.getString("detectName"));
				Details.put("finalSrc", rs.getString("finalSrc"));
				
				if(rs.getString("result")!=null && rs.getString("result")!="")
				{
					Details.put("result", JSONObject.parseObject(rs.getString("result")));
				}
				Details.put("state", rs.getInt("state"));
				
				String uploadSrc = rs.getString("uploadSrc");
				Details.put("fileSuffix", uploadSrc.substring(uploadSrc.lastIndexOf(".")+1).toUpperCase());
				
				if (rs.getTimestamp("addTime") != null) {
					String Time = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(rs.getTimestamp("addTime"));
					Details.put("addTime", Time);
				} else {
					Details.put("addTime", "未知");
				}
				
				Result.put("codeInfo", Details);
			}
			Result.put("ResultCode", "SUCCESS");

		} catch (SQLException e) {
			log.error("[LoadACodeDetect] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	
	}
	
	public JSONObject LoadACodeAnals( JSONObject Config )
	{
		String SQL_Load = "SELECT codeName, uploadSrc, finalSrc, cpgJsonSrc, funcNameSrc, addTime, result, state FROM rissplat.code_anal WHERE ava = 1 AND fromID = ? AND codeID = ?;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();

		try {
			PreparedStatement prep = null;
			ResultSet rs;
			//int sysType = GeneralGetUtil.getsysType(Config.getString("sysID"), conn);
			//if (sysType == 66 && orgID == 0) {
			//	prep = conn.prepareStatement(SQL_Media_All);
			//} else {
				prep = conn.prepareStatement(SQL_Load);
//				if (sysType != 66) {
//					orgID = GeneralGetUtil.getLinkedOrg1(sysID, conn);
//				}
				prep.setString(1, Config.getString("sysID"));
				prep.setString(2, Config.getString("codeID"));
			//
			rs = prep.executeQuery();

			while (rs.next()) {
				JSONObject Details = new JSONObject();
				Details.put("codeName", rs.getString("codeName"));
				Details.put("finalSrc", rs.getString("finalSrc"));
				Details.put("cpgJsonSrc", rs.getString("cpgJsonSrc"));
				Details.put("funcNameSrc", rs.getString("funcNameSrc"));
				if(rs.getString("result")!=null && rs.getString("result")!="")
				{
					Details.put("result", JSONObject.parseObject(rs.getString("result")));
				}
				Details.put("state", rs.getInt("state"));
				
				String uploadSrc = rs.getString("uploadSrc");
				Details.put("fileSuffix", uploadSrc.substring(uploadSrc.lastIndexOf(".")+1).toUpperCase());
				
				if (rs.getTimestamp("addTime") != null) {
					String Time = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(rs.getTimestamp("addTime"));
					Details.put("addTime", Time);
				} else {
					Details.put("addTime", "未知");
				}
				
				Result.put("codeInfo", Details);
			}
			Result.put("ResultCode", "SUCCESS");

		} catch (SQLException e) {
			log.error("[LoadACodeAnals] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	
	}

	public JSONObject LoadAllCodeVulDetect( JSONObject Config )
	{
		//finalSrc, cpgJsonSrc, funcNameSrc, 
		String SQL_Load = "SELECT llmID, fileName, uploadSrc, addTime, state FROM rissplat.vul_llm WHERE ava = 1 AND fromID = ? ORDER BY addTime DESC;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();
		JSONArray Codes = new JSONArray();

		try {
			PreparedStatement prep = null;
			ResultSet rs;
			//int sysType = GeneralGetUtil.getsysType(Config.getString("sysID"), conn);
			//if (sysType == 66 && orgID == 0) {
			//	prep = conn.prepareStatement(SQL_Media_All);
			//} else {
				prep = conn.prepareStatement(SQL_Load);
//				if (sysType != 66) {
//					orgID = GeneralGetUtil.getLinkedOrg1(sysID, conn);
//				}
				prep.setString(1, Config.getString("sysID"));
			//
			rs = prep.executeQuery();

			while (rs.next()) {
				JSONObject Details = new JSONObject();
				Details.put("codeID", rs.getString("llmID"));
				Details.put("codeName", rs.getString("fileName"));
				//Details.put("finalSrc", rs.getString("finalSrc"));
				//Details.put("cpgJsonSrc", rs.getString("cpgJsonSrc"));
				//Details.put("funcNameSrc", rs.getString("funcNameSrc"));
//				if(rs.getString("result")!=null && rs.getString("result")!="")
//				{
//					Details.put("result", JSONObject.parseObject(rs.getString("result")));
//				}
				Details.put("state", rs.getInt("state"));
				
				String uploadSrc = rs.getString("uploadSrc");
				Details.put("fileSuffix", uploadSrc.substring(uploadSrc.lastIndexOf(".")+1).toUpperCase());
				
				if (rs.getTimestamp("addTime") != null) {
					String Time = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(rs.getTimestamp("addTime"));
					Details.put("addTime", Time);
				} else {
					Details.put("addTime", "未知");
				}
				
				Codes.add(Details);
			}
			Result.put("Codes", Codes);
			Result.put("ResultCode", "SUCCESS");

		} catch (SQLException e) {
			log.error("[LoadAllCodeVulDetect] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	
	}
	public JSONObject LoadAllCodeDetect( JSONObject Config )
	{
		//finalSrc, cpgJsonSrc, funcNameSrc, 
		String SQL_Load = "SELECT detectID, detectName, uploadSrc, addTime, result, state FROM rissplat.vul_detect WHERE ava = 1 AND fromID = ? ORDER BY addTime DESC;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();
		JSONArray Codes = new JSONArray();

		try {
			PreparedStatement prep = null;
			ResultSet rs;
			//int sysType = GeneralGetUtil.getsysType(Config.getString("sysID"), conn);
			//if (sysType == 66 && orgID == 0) {
			//	prep = conn.prepareStatement(SQL_Media_All);
			//} else {
				prep = conn.prepareStatement(SQL_Load);
//				if (sysType != 66) {
//					orgID = GeneralGetUtil.getLinkedOrg1(sysID, conn);
//				}
				prep.setString(1, Config.getString("sysID"));
			//
			rs = prep.executeQuery();

			while (rs.next()) {
				JSONObject Details = new JSONObject();
				Details.put("codeID", rs.getString("detectID"));
				Details.put("codeName", rs.getString("detectName"));
				//Details.put("finalSrc", rs.getString("finalSrc"));
				//Details.put("cpgJsonSrc", rs.getString("cpgJsonSrc"));
				//Details.put("funcNameSrc", rs.getString("funcNameSrc"));
				if(rs.getString("result")!=null && rs.getString("result")!="")
				{
					Details.put("result", JSONObject.parseObject(rs.getString("result")));
				}
				Details.put("state", rs.getInt("state"));
				
				String uploadSrc = rs.getString("uploadSrc");
				Details.put("fileSuffix", uploadSrc.substring(uploadSrc.lastIndexOf(".")+1).toUpperCase());
				
				if (rs.getTimestamp("addTime") != null) {
					String Time = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(rs.getTimestamp("addTime"));
					Details.put("addTime", Time);
				} else {
					Details.put("addTime", "未知");
				}
				
				Codes.add(Details);
			}
			Result.put("Codes", Codes);
			Result.put("ResultCode", "SUCCESS");

		} catch (SQLException e) {
			log.error("[LoadAllCodeDetect] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	
	}
	
	public JSONObject LoadAllCodeAnals( JSONObject Config )
	{
		//finalSrc, cpgJsonSrc, funcNameSrc, 
		String SQL_Load = "SELECT codeID, codeName, uploadSrc, addTime, result, state FROM rissplat.code_anal WHERE ava = 1 AND fromID = ? ORDER BY addTime DESC;";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();
		JSONArray Codes = new JSONArray();

		try {
			PreparedStatement prep = null;
			ResultSet rs;
			//int sysType = GeneralGetUtil.getsysType(Config.getString("sysID"), conn);
			//if (sysType == 66 && orgID == 0) {
			//	prep = conn.prepareStatement(SQL_Media_All);
			//} else {
				prep = conn.prepareStatement(SQL_Load);
//				if (sysType != 66) {
//					orgID = GeneralGetUtil.getLinkedOrg1(sysID, conn);
//				}
				prep.setString(1, Config.getString("sysID"));
			//
			rs = prep.executeQuery();

			while (rs.next()) {
				JSONObject Details = new JSONObject();
				Details.put("codeID", rs.getString("codeID"));
				Details.put("codeName", rs.getString("codeName"));
				//Details.put("finalSrc", rs.getString("finalSrc"));
				//Details.put("cpgJsonSrc", rs.getString("cpgJsonSrc"));
				//Details.put("funcNameSrc", rs.getString("funcNameSrc"));
				if(rs.getString("result")!=null && rs.getString("result")!="")
				{
					Details.put("result", JSONObject.parseObject(rs.getString("result")));
				}
				Details.put("state", rs.getInt("state"));
				
				String uploadSrc = rs.getString("uploadSrc");
				Details.put("fileSuffix", uploadSrc.substring(uploadSrc.lastIndexOf(".")+1).toUpperCase());
				
				if (rs.getTimestamp("addTime") != null) {
					String Time = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(rs.getTimestamp("addTime"));
					Details.put("addTime", Time);
				} else {
					Details.put("addTime", "未知");
				}
				
				Codes.add(Details);
			}
			Result.put("Codes", Codes);
			Result.put("ResultCode", "SUCCESS");

		} catch (SQLException e) {
			log.error("[LoadAllCodeAnals] [SQL] " + Config.getString("sysID"));
			Result.put("ResultCode", "FAILED");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	
	}
	
	public JSONObject CodeVulDetect( JSONObject codeInfo )
	{
		//System.out.println(codeInfo.toJSONString());
		String SQL_CodeDetectAdd = "INSERT INTO rissplat.vul_llm (llmID, fileName, fromID, uploadSrc) VALUES (?,?,?,?);";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();
		String codeID = codeInfo.getString("codeID");
		String uploadSrc = codeInfo.getString("uploadSrc");
		try {
			
			PreparedStatement prep = conn.prepareStatement(SQL_CodeDetectAdd);
			prep.setString(1, codeID);
			prep.setString(2, codeInfo.getString("codeName"));
			prep.setString(3, codeInfo.getString("sysID"));
			prep.setString(4, uploadSrc);
			
			prep.executeUpdate();

			Result.put("SQLResultCode", "SUCCESS");
			Result.put("codeID", codeID);
			
			GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 301, 1,  codeInfo.getString("IP")), conn);

			OkHttpClient client = new OkHttpClient();
			RequestBody formBody = new FormBody.Builder()
			        .add("llmID", codeID).add("filePath", uploadSrc).add("modelName", "gpt-4-1106-preview")
			        .build();
			
			//RequestBody body = RequestBody.create(PostDetails.toJSONBBytes(), JSON);
			Request request = new Request.Builder()
					.url("https://rissplattool.dingdang.tech/ProcessByLLMS")
					.addHeader("VisitCode", "@D9bF&1cD21Riss")
					.post(formBody)
					.build();
			try {
				Response response = client.newCall(request).execute();
				try {
					Result.put("Result", JSONObject.parse(response.body().string()));
					//System.out.println(JSONObject.parse(response.body().string()));
			    } catch (Exception e) {
					Result.put("Result", "返回值错误");
			    }
				Result.put("ResultCode", "SUCCESS");
				GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 302, 1,  codeInfo.getString("IP")), conn);

			} catch (IOException e) {
				Result.put("ResultCode", "ERROR");
				GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 302, 0,  codeInfo.getString("IP")), conn);

				e.printStackTrace();
			}
			
		} catch (SQLException e) {
			log.error("[CodeVulDetect] [SQL] " + codeInfo.getString("sysID"));
			Result.put("SQLResultCode", "FAILED");
			GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 301, 0,  codeInfo.getString("IP")), conn);
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	}
	
	public JSONObject CodeDetect( JSONObject codeInfo )
	{
		//System.out.println(codeInfo.toJSONString());
		String SQL_CodeDetectAdd = "INSERT INTO rissplat.vul_detect (detectID, detectName, fromID, uploadSrc) VALUES (?,?,?,?);";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();
		String codeID = codeInfo.getString("codeID");
		String uploadSrc = codeInfo.getString("uploadSrc");
		try {
			
			PreparedStatement prep = conn.prepareStatement(SQL_CodeDetectAdd);
			prep.setString(1, codeID);
			prep.setString(2, codeInfo.getString("codeName"));
			prep.setString(3, codeInfo.getString("sysID"));
			prep.setString(4, uploadSrc);
			
			prep.executeUpdate();

			Result.put("SQLResultCode", "SUCCESS");
			Result.put("codeID", codeID);
			
			GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 301, 1,  codeInfo.getString("IP")), conn);

			OkHttpClient client = new OkHttpClient();
			RequestBody formBody = new FormBody.Builder()
			        .add("vulDetectID", codeID).add("filePath", uploadSrc)
			        .build();
			
			//RequestBody body = RequestBody.create(PostDetails.toJSONBBytes(), JSON);
			Request request = new Request.Builder()
					.url("https://rissplattool.dingdang.tech/VulDetectS").post(formBody)
					.build();
			try {
				Response response = client.newCall(request).execute();
				try {
					Result.put("Result", JSONObject.parse(response.body().string()));
					//System.out.println(JSONObject.parse(response.body().string()));
			    } catch (Exception e) {
					Result.put("Result", "返回值错误");
			    }
				Result.put("ResultCode", "SUCCESS");
				GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 302, 1,  codeInfo.getString("IP")), conn);

			} catch (IOException e) {
				Result.put("ResultCode", "ERROR");
				GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 302, 0,  codeInfo.getString("IP")), conn);

				e.printStackTrace();
			}
			
		} catch (SQLException e) {
			log.error("[CodeDetect] [SQL] " + codeInfo.getString("sysID"));
			Result.put("SQLResultCode", "FAILED");
			GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 301, 0,  codeInfo.getString("IP")), conn);
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	}

	public JSONObject CodeAnal( JSONObject codeInfo )
	{
		//System.out.println(codeInfo.toJSONString());
		String SQL_CodeAnalAdd = "INSERT INTO rissplat.code_anal (codeID, codeName, fromID, uploadSrc) VALUES (?,?,?,?);";
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();
		String codeID = codeInfo.getString("codeID");
		String uploadSrc = codeInfo.getString("uploadSrc");
		try {
			
			PreparedStatement prep = conn.prepareStatement(SQL_CodeAnalAdd);
			prep.setString(1, codeID);
			prep.setString(2, codeInfo.getString("codeName"));
			prep.setString(3, codeInfo.getString("sysID"));
			prep.setString(4, uploadSrc);
			
			prep.executeUpdate();

			Result.put("SQLResultCode", "SUCCESS");
			Result.put("codeID", codeID);
			
			GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 201, 1,  codeInfo.getString("IP")), conn);

			OkHttpClient client = new OkHttpClient();
			RequestBody formBody = new FormBody.Builder()
			        .add("codeID", codeID).add("uploadSrc", uploadSrc)
			        .build();
			
			//RequestBody body = RequestBody.create(PostDetails.toJSONBBytes(), JSON);
			Request request = new Request.Builder()
					.url("https://rissplattool.dingdang.tech/CodeAnalyzeS").post(formBody)
					.build();
			try {
				Response response = client.newCall(request).execute();
				try {
					Result.put("Result", JSONObject.parse(response.body().string()));
			    } catch (Exception e) {
					Result.put("Result", "返回值错误");
			    }
				Result.put("ResultCode", "SUCCESS");
				GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 202, 1,  codeInfo.getString("IP")), conn);

			} catch (IOException e) {
				Result.put("ResultCode", "ERROR");
				GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 202, 0,  codeInfo.getString("IP")), conn);

				e.printStackTrace();
			}
			
		} catch (SQLException e) {
			log.error("[CodeAnal] [SQL] " + codeInfo.getString("sysID"));
			Result.put("SQLResultCode", "FAILED");
			GeneralGetUtil.generallog(new Log_general(codeInfo.getString("sysID"), codeID, null, 201, 0,  codeInfo.getString("IP")), conn);
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	}

}
