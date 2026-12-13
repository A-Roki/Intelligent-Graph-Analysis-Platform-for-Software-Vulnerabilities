package web;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.alibaba.fastjson2.JSONObject;

import dao.CodeAnalDao;
import dao.CodeAnalDaoImpl;
import entity.JWTUtil;

/**
 * Servlet implementation class DeleteCodeVulDetectS
 */
@WebServlet("/DeleteCodeVulDetectS")
public class DeleteCodeVulDetectS extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static Logger log = LogManager.getLogger(DeleteCodeVulDetectS.class);
	private static final String ServletName = "DeleteCodeVulDetectS";
    
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("utf-8");
	    response.setContentType("text/html;charset=utf-8");
	    
		//doGet(request, response);
		log.warn("["+ServletName+"拒绝访问] " + request.getRemoteAddr());
		response.getWriter().write("拒绝访问。 Access Denied.");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
	    response.setContentType("text/html;charset=utf-8");
	    
	    Cookie[] cookies = request.getCookies();
	    String sysID = JWTUtil.CookieToUser(cookies);
    	PrintWriter writer = response.getWriter();
	    
    	//sysID正常
	    if(sysID != null)
	    {
	    	CodeAnalDao tempdao = new CodeAnalDaoImpl();
	    	JSONObject Config = new JSONObject();
	    	Config.put("sysID", sysID);
	    	Config.put("codeID", request.getParameter("codeID"));
	    	writer.write(tempdao.DeleteCodeVulDetect(Config).toJSONString());
	    }
	    //sysID异常
	    else
	    {
			writer.write("NULL");
			log.warn("["+ServletName+"] [sysID IS NULL] " + request.getRemoteAddr());
	    }
	}
}
