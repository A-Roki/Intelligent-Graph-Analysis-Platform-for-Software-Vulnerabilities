package entity;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GeneralGetUtil {
	
	private static Logger log = LogManager.getLogger(GeneralGetUtil.class);

	public static int getsysType(String sysID, Connection conn) {
		String SQL = "SELECT sysType FROM rissplat.login where sysID = ?";
		int sysType = 0;
		try {
			PreparedStatement prep = conn.prepareStatement(SQL);
			prep.setString(1, sysID);
			ResultSet rs = prep.executeQuery();
			while (rs.next()) {
				sysType = rs.getInt("sysType");
			}
		} catch (SQLException e) {
			log.error("[getsysType] [SQL] "+sysID);
			e.printStackTrace();
		}
		return sysType;
	}
	
	public static void generallog(Log_general log ,Connection conn) {
        String SQL = "INSERT INTO log_general (fromID, toID, log, type, state, logTime, logIP)"
                + " VALUES(?,?,?,?,?,?,?)";
        try {
            PreparedStatement prep = conn.prepareStatement(SQL);
            prep.setString(1, log.getFromID());
            prep.setString(2, log.getToID());
            prep.setString(3, log.getLog());
            prep.setInt(4, log.getType());
            prep.setInt(5, log.getState());
            prep.setTimestamp(6, new Timestamp(new Date().getTime()));
            prep.setString(7, log.getLogIP());

            prep.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
	

	public static String getIPAddress(HttpServletRequest request) {
		String ip = request.getHeader("x-forwarded-for");
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("Proxy-Client-IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("WL-Proxy-Client-IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("HTTP_CLIENT_IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("HTTP_X_FORWARDED_FOR");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getRemoteAddr();
		}
		return ip;
	}
	
	/**
	 * 将字符串转换为MD5
	 * @param plainText
	 * @return
	 */
	public static String stringToMD5(String plainText) {
		byte[] secretBytes = null;
		try {
			secretBytes = MessageDigest.getInstance("md5").digest(plainText.getBytes());
		} catch (NoSuchAlgorithmException e) {
			log.warn("[登录时MD5转换失败] " + plainText);
			throw new RuntimeException("Secret Failed");
		}
		String md5code = new BigInteger(1, secretBytes).toString(16);
		for (int i = 0; i < 32 - md5code.length(); i++) {
			md5code = "0" + md5code;
		}
		return md5code;
	}

}
