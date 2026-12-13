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

public class ProcessByLLMS extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public ProcessByLLMS() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setStatus(HttpServletResponse.SC_FORBIDDEN);
		PrintWriter out = response.getWriter();
		out.write("ACCESS DENIED");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("ProcessByLLMS~~~~~~~~~~~~~~~~~~~~~~");
		request.setCharacterEncoding("utf-8");
        response.setContentType("text/html;charset=utf-8");
        String visitCodeHeader = request.getHeader("VisitCode");
        if (visitCodeHeader != null && visitCodeHeader.equals("@D9bF&1cD21Riss")) {
        	String result = "{\"resultCode\":\"FAILED\"}";
            Map<String, String> map = new HashMap<String, String>();
            RISSPlatDao dao = new RISSPlatDaoImpl();
            
            String filePath = request.getParameter("filePath");
            String llmID = request.getParameter("llmID");
            String modelName = request.getParameter("modelName");
            
            System.out.println("JavaS->" + filePath);
            System.out.println("JavaS->" + llmID);
            System.out.println("JavaS->" + modelName);
            
            if(filePath != null && !"undefined".equals(filePath) && 
               llmID != null && !"undefined".equals(llmID) && 
               modelName != null && !"undefined".equals(modelName)) {
            	if("gpt-3.5-turbo-1106".equals(modelName) || "gpt-4-1106-preview".equals(modelName)) {
            		Thread thread = new Thread() {
        	            @Override
        	            public void run() {
        	            	dao.processByLLM(filePath, llmID, modelName);
        	            }
        	        };
        	        thread.start();
        			map.put("resultCode", "SUCCESS");
            	} else {
            		map.put("resultCode", "INVALID_MODEL");
            	}
            	result = JSON.toJSONString(map);
            }
            
            PrintWriter out = response.getWriter();
    		out.write(result);
        } else {
            // 请求头不符合要求，拒绝请求
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            PrintWriter out = response.getWriter();
            out.write("Access Denied - Invalid Header");
        }
	}
}
