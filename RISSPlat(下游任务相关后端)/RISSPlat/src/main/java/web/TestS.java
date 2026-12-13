package web;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSON;

import util.DBUtil;

/**
 * Servlet implementation class TestS
 */
public class TestS extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestS() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
        response.setContentType("text/html;charset=utf-8");
        String stayTime = request.getParameter("stayTime");
        System.out.println("TestS-->" + stayTime);
		PrintWriter out = response.getWriter();
		out.write("TestSAAA-->" + stayTime);
//        // 获取当前时间  
//        LocalDateTime now = LocalDateTime.now();
//        // 格式化当前时间  
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");  
//        String formattedNow = now.format(formatter);  
//        System.out.println("格式化后的当前时间: " + formattedNow);  
//        
//		Connection conn = DBUtil.getConnection();
//		Map<String, String> map = new HashMap<String, String>();
//		String result = "ORIGIN";
//		
//		String 查询 = "SELECT * FROM rissplat.vul_llm where ID = ?;";
//		PreparedStatement prep;
//		try {
//			prep = conn.prepareStatement(查询);
//			prep.setInt(1, 4);
//			ResultSet rs = prep.executeQuery();
//			if (rs.next()) {
//				map.put("message", "xxx");
//				map.put("result", rs.getString("result"));
//				result = JSON.toJSONString(map);
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		} finally {
//			DBUtil.close(conn);
//		}
//		PrintWriter out = response.getWriter();
//		out.write(result);
//		
//		// 获取当前时间  
//        LocalDateTime now2 = LocalDateTime.now();
//        // 格式化当前时间   
//        String formattedNow2 = now2.format(formatter);  
//        System.out.println("格式化后的当前时间2: " + formattedNow2);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
