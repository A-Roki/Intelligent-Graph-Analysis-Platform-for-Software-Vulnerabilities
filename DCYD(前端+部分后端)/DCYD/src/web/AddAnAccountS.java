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
import entity.GeneralGetUtil;
import entity.JWTUtil;

/**
 * Servlet implementation class AddAnAccountS
 */
@WebServlet("/AddAnAccountS")
public class AddAnAccountS extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static Logger log = LogManager.getLogger(AddAnAccountS.class);
	private static final String ServletName = "AddAnAccountS";
    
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
	    	Config.put("IP", GeneralGetUtil.getIPAddress(request));
	    	if(request.getParameterMap().containsKey("addTEL")
	    			 && request.getParameterMap().containsKey("addName")
	    			 && request.getParameterMap().containsKey("addDept")
	    			 && request.getParameterMap().containsKey("addAccountBranch")
	    			 && request.getParameterMap().containsKey("addType"))
	    	{
	    		Config.put("addTEL", request.getParameter("addTEL"));
	    		Config.put("addName", request.getParameter("addName"));
	    		Config.put("addDept", request.getParameter("addDept"));
	    		Config.put("addAccountBranch", request.getParameter("addAccountBranch"));
	    		Config.put("addType", request.getParameter("addType"));
		    	writer.write( tempdao.AddAnAccount(Config).toJSONString() );
	    	}
	    	else
	    	{
	    		writer.write("NULL");
				log.warn("["+ServletName+"] [something IS NULL] " + request.getRemoteAddr());
	    	}
	    }
	    //sysID异常
	    else
	    {
			writer.write("NULL");
			log.warn("["+ServletName+"] [sysID IS NULL] " + request.getRemoteAddr());
	    }
	}
}
