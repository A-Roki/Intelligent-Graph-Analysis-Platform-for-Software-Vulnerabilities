package web;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.alibaba.fastjson2.JSONObject;

import dao.UserDao;
import dao.UserDaoImpl;
import entity.GeneralGetUtil;
import entity.JWTUtil;
import entity.Log_login;
import entity.User;

/**
 * Servlet implementation class LoginS
 */
@WebServlet("/LoginS")
public class LoginS extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static Logger log = LogManager.getLogger(LoginS.class);

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//doGet(request, response);
		log.warn("[LoginS拒绝访问] " + request.getRemoteAddr());
		response.getWriter().write("拒绝访问。 Access Denied.");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		request.setCharacterEncoding("utf-8");
		response.setContentType("text/html;charset=utf-8");
		JSONObject WriteReturn = new JSONObject();
		
		String phoneNum = request.getParameter("phoneNum");
		String password = GeneralGetUtil.stringToMD5(request.getParameter("pwd"));
		
		log.info("[进入LoginS] " + phoneNum + " " + request.getRemoteAddr());

		UserDao dao = new UserDaoImpl();
		Log_login login = new Log_login();
		
		if (dao.canLogin( phoneNum,request.getRemoteAddr()) >= 5 ) {

			log.info("[LoginS当日密码错误次数过多] " + phoneNum);
			WriteReturn.put("ReturnCode", "TooMuch");
			
			login.setSysID("N/A");
			login.setSysPhone(phoneNum);
			login.setLog_type(1);
			login.setSuccess(-2);
			login.setLogIP(request.getRemoteAddr());
			dao.loginlog(login);
			
		} else {
			
			User user = dao.toLogin(phoneNum);
			HttpSession session = request.getSession();

			if (user != null) {
				// 进一步比较密码
				if (user.getPwd().equals(password)) {
					//session.setAttribute("LoginedUser", user.getSysID());
					session.setMaxInactiveInterval(3600);
					login.setSysID(user.getSysID());
					login.setSysName(user.getSysName());
					login.setSysOrg(user.getSysOrg());
					login.setSysDept(user.getSysDept());
					login.setSysPhone(phoneNum);
					login.setLog_type(1);
					login.setSuccess(1);
					login.setLogIP(request.getRemoteAddr());
					dao.loginlog(login);
					
					log.info("[LoginS] [Logined] " + phoneNum);
					WriteReturn.put("UserName", user.getSysName());
					WriteReturn.put("ReturnCode", "Logined");
					WriteReturn.put("AuthToken", JWTUtil.GenerateJWT(user.getSysID()));
					/*********************** 记住账号密码 **************************/
//	                Cookie cookie = new Cookie("sysID",phonenum);
//	                cookie.setPath("/");
//	                cookie.setMaxAge(7 * 24 * 60 * 60);
//	                response.addCookie(cookie);
//	                cookie = new Cookie("password",password);
//	                cookie.setPath("/");
//	                cookie.setMaxAge(7 * 24 * 60 * 60);
//	                response.addCookie(cookie);
					/*********************** 记住账号密码 **************************/
				}
				//密码错误
				else {
					login.setSysID(user.getSysID());
					login.setSysName(user.getSysName());
					login.setSysOrg(user.getSysOrg());
					login.setSysDept(user.getSysDept());
					login.setSysPhone(phoneNum);
					login.setLog_type(1);
					login.setSuccess(0);
					login.setLogIP(request.getRemoteAddr());
					dao.loginlog(login);
					log.info("[LoginS] [Failed] " + phoneNum);
					WriteReturn.put("ReturnCode", "NotExist");
				}
			} else {
				login.setSysID("N/A");
				login.setSysPhone(phoneNum);
				login.setLog_type(1);
				login.setSuccess(-1);
				login.setLogIP(request.getRemoteAddr());
				dao.loginlog(login);
				log.info("[LoginS] [NotExist] " + phoneNum);
				WriteReturn.put("ReturnCode", "NotExist");
			}
		}
		
		response.getWriter().write(WriteReturn.toJSONString());
	}

}
