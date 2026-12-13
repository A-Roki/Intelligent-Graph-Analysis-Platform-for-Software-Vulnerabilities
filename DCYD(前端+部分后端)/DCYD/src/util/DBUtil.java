package util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {
    
    static String driver, url, username, password;
    
    static {
        Properties prop = new Properties();
        InputStream in = DBUtil.class.getClassLoader().getResourceAsStream("util/db.properties");
        try {
            prop.load(in);
            
            driver = prop.getProperty("driver");
            url = prop.getProperty("url");
            username = prop.getProperty("username");
            password = prop.getProperty("password");
            
            //System.out.println(driver+","+url+","+username+"."+password);
            
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    
    //封装链接数据库的方法
    
    public static Connection getConnection() {
        Connection conn = null;
        try {
            
            Class.forName(driver);  //加载驱动
            conn = DriverManager.getConnection(url,username,password);
            
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return conn;
    }
    
    public static void close(Connection conn) {
        if( conn == null )
        {
            return;
        }
        else
        {
            try {
                conn.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
    
    public static void main(String[] args) {
        Connection conn = DBUtil.getConnection();
        System.out.println(conn);
        DBUtil.close(conn);
    }
    
}
