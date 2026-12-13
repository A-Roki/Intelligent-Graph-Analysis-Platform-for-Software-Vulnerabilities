package web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson.JSON;

import dao.RISSPlatDao;
import dao.RISSPlatDaoImpl;
/**
 * Servlet implementation class CodeAnalyzeS
 */
public class CodeAnalyzeS extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("CodeAnalyzeS~~~~~~~~~~~~~~~~~~~~~~");
		request.setCharacterEncoding("utf-8");
        response.setContentType("text/html;charset=utf-8");
        String result = "{\"resultCode\":\"FAILED\"}";
        
        Map<String, String> map = new HashMap<String, String>();
		final RISSPlatDao dao = new RISSPlatDaoImpl();
		final String uploadSrc = request.getParameter("uploadSrc");
		final String codeID = request.getParameter("codeID");
		
		
		if (uploadSrc != null && !"undefined".equals(uploadSrc) && codeID != null && !"undefined".equals(codeID)) {
			Thread thread = new Thread() {
	            @Override
	            public void run() {
	            	dao.codeAnalyze(uploadSrc, codeID);
	            }
	        };
	        thread.start();
			map.put("resultCode", "SUCCESS");
			result = JSON.toJSONString(map);
		}
		
		PrintWriter out = response.getWriter();
		out.write(result);
	}
}
