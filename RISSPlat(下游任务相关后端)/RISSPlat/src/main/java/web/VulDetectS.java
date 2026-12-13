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
 * Servlet implementation class VulDetectS
 */
public class VulDetectS extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public VulDetectS() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("VulDetectS~~~~~~~~~~~~~~~~~~~~~~");
		request.setCharacterEncoding("utf-8");
        response.setContentType("text/html;charset=utf-8");
        String result = "{\"resultCode\":\"FAILED\"}";
        
        Map<String, String> map = new HashMap<String, String>();
        RISSPlatDao dao = new RISSPlatDaoImpl();
        
        String filePath = request.getParameter("filePath");
        String vulDetectID = request.getParameter("vulDetectID");
        
        if(filePath != null && !"undefined".equals(filePath) && vulDetectID != null && !"undefined".equals(vulDetectID)) {
        	Thread thread = new Thread() {
	            @Override
	            public void run() {
	            	dao.vulDetect(filePath, vulDetectID);
	            }
	        };
	        thread.start();
			map.put("resultCode", "SUCCESS");
			result = JSON.toJSONString(map);
        }
        
        PrintWriter out = response.getWriter();
		out.write(result);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request,response);
	}

}
