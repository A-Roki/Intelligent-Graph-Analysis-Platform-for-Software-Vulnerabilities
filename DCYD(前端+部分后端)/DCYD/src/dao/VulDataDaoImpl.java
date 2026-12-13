package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;

import util.DBUtil;

public class VulDataDaoImpl implements VulDataDao {
	
	private static Logger log = LogManager.getLogger(VulDataDaoImpl.class);

	public JSONObject loadAllVulGithubData(JSONObject Config)
	{
		String SQL_漏洞库 = "SELECT * FROM rissplat.vul_github_dataset WHERE ava = 1;";
		
		JSONObject Result = new JSONObject();
		Connection conn = DBUtil.getConnection();
		try {

			PreparedStatement prep;
			JSONArray 漏洞数据 = new JSONArray();
			prep = conn.prepareStatement(SQL_漏洞库);
			ResultSet rs = prep.executeQuery();
			while(rs.next())
			{
				JSONObject 漏洞 = new JSONObject();
				漏洞.put("vulID", rs.getString("vul_id"));
				
				if(rs.getString("cve_id") == null || rs.getString("cve_id").equals("") )
				{
					漏洞.put("cveID", "-");
				}
				else
				{
					漏洞.put("cveID", rs.getString("cve_id"));
				}
				
				if(rs.getString("cve_page") == null || rs.getString("cve_page").equals("") )
				{
					漏洞.put("cvePage", "");
				}
				else
				{
					漏洞.put("cvePage", rs.getString("cve_page"));
				}
				
				if(rs.getString("cwe_id") == null)
				{
					漏洞.put("cweID", "-");
				}
				else
				{
					漏洞.put("cweID", rs.getString("cwe_id"));
				}
				
				if(rs.getString("access_complexity") == null)
				{
					漏洞.put("aC", "-");
				}
				else
				{
					漏洞.put("aC", rs.getString("access_complexity"));
				}
				
				if(rs.getString("confidentiality_impact") == null)
				{
					漏洞.put("cI", "-");
				}
				else
				{
					漏洞.put("cI", rs.getString("confidentiality_impact"));
				}
				
				if(rs.getString("integrity_impact") == null)
				{
					漏洞.put("iI", "-");
				}
				else
				{
					漏洞.put("iI", rs.getString("integrity_impact"));
				}
				
				if(rs.getString("score") == null)
				{
					漏洞.put("score", "");
				}
				else
				{
					漏洞.put("score", rs.getString("score"));
				}
				
				
				if (rs.getTimestamp("update_date") != null) {
					String Time = new SimpleDateFormat("yyyy-MM-dd").format(rs.getTimestamp("update_date"));
					漏洞.put("uD", Time);
				} else {
					漏洞.put("uD", "-");
				}
				
				if(rs.getString("vulnerability_classification") == null)
				{
					漏洞.put("vC", "-");
				}
				else
				{
					漏洞.put("vC", rs.getString("vulnerability_classification"));
				}
				
				if(rs.getString("lang") == null)
				{
					漏洞.put("lang", "-");
				}
				else
				{
					漏洞.put("lang", rs.getString("lang"));
				}
				
				if(rs.getString("project") == null)
				{
					漏洞.put("pro", "-");
				}
				else
				{
					漏洞.put("pro", rs.getString("project"));
				}
				
				漏洞数据.add(漏洞);
			}
			
			Result.put("data", 漏洞数据);
			
			Result.put("ResultCode", "SUCCESS");
	
		} catch (SQLException e) {
			Result.put("ResultCode", "FAILED");
			log.error("[loadAllVulGithubData] [SQL]");
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
		return Result;
	}

}
