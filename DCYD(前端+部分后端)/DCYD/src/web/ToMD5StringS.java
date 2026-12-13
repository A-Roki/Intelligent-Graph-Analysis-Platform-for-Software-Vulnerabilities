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

import entity.GeneralGetUtil;
import entity.JWTUtil;

/**
 * Servlet implementation class ToMD5StringS
 */
@WebServlet("/ToMD5StringS")
public class ToMD5StringS extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static Logger log = LogManager.getLogger(LoadAllOrgS.class);
	private static final String ServletName = "LoadAllOrgS";
    
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("utf-8");
	    response.setContentType("text/html;charset=utf-8");
	    
	    doPost(request, response);
		//log.warn("["+ServletName+"拒绝访问] " + request.getRemoteAddr());
		//response.getWriter().write("拒绝访问。 Access Denied.");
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
	    	String MD5 = "";
	    	if(request.getParameterMap().containsKey("String"))
	    	{
	    		MD5 = GeneralGetUtil.stringToMD5(request.getParameter("String"));
	    	}
	    	writer.write( MD5 );
	    }
	    //sysID异常
	    else
	    {
			writer.write("NULL");
			log.warn("["+ServletName+"] [sysID IS NULL] " + request.getRemoteAddr());
	    }
	}
}
