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

import dao.UserDao;
import dao.UserDaoImpl;
import entity.JWTUtil;

/**
 * Servlet implementation class LoadAllOrgS
 */
@WebServlet("/LoadAllOrgS")
public class LoadAllOrgS extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static Logger log = LogManager.getLogger(LoadAllOrgS.class);
	private static final String ServletName = "LoadAllOrgS";
    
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
	    	UserDao tempdao = new UserDaoImpl();
	    	JSONObject Config = new JSONObject();
	    	Config.put("sysID", sysID);
	    	if(request.getParameterMap().containsKey("orgType"))
	    	{
	    		Config.put("orgType", request.getParameter("orgType"));
	    	}
	    	writer.write( tempdao.LoadAllOrgs(Config).toJSONString() );
	    }
	    //sysID异常
	    else
	    {
			writer.write("NULL");
			log.warn("["+ServletName+"] [sysID IS NULL] " + request.getRemoteAddr());
	    }
	}
}
