package web;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LogoutS
 */
@WebServlet("/LogoutS")
public class LogoutS extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public static String TARGET_URL = "https://rissplat.dingdang.tech";

    /**
     * @see HttpServlet#HttpServlet()
     */
    public LogoutS() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("utf-8");
	    response.setContentType("text/html;charset=utf-8");

		if(request.getRemoteAddr().equals("0:0:0:0:0:0:0:1"))
		{
			TARGET_URL= "http://localhost:8080/DCYD/";
		}
		
		Cookie newcookie = new Cookie("AuthToken", null);
		newcookie.setMaxAge(0);
		response.addCookie(newcookie);
		newcookie = new Cookie("UserName", null);
		newcookie.setMaxAge(0);
		response.addCookie(newcookie);
		response.sendRedirect(TARGET_URL);
		return;
	}

}
