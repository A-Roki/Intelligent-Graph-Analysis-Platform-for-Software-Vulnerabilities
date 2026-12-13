package entity;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.util.AntPathMatcher;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;

public class GeneralAccessControl implements Filter{

	public static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();
	public static String TARGET_URL = "https://rissplat.dingdang.tech";
	private static Logger log = LogManager.getLogger(GeneralAccessControl.class);

	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
			throws IOException, ServletException {
		
		HttpServletRequest request = (HttpServletRequest) servletRequest;
		HttpServletResponse response = (HttpServletResponse) servletResponse;
	    
		// 获取本次请求的URI
		String requestURI = request.getRequestURI();
		// 判断用户是否需要登录校验

		if(request.getRemoteAddr().equals("0:0:0:0:0:0:0:1"))
		{
			TARGET_URL= "http://localhost:8080/DCYD/";
		}
		// 定义不需要处理的路径包含请求的静态资源
		String[] URLS = new String[] { "/DCYD/LoginS", "/DCYD/LogoutS", "/DCYD/ResetPwdVerCodeGetS", "/DCYD/ResetPwdS", "/DCYD/login.jsp",
				"/DCYD/assets/**", "/DCYD/favicon.ico","/DCYD/404.jsp","/DCYD/500.jsp",
				"/DCYD/forget.jsp", "/DCYD/TAYCoffeeRedeem.jsp", "/DCYD/WeChatMini/**"

				, "/LoginS", "/LogoutS", "/ResetPwdVerCodeGetS", "/ResetPwdS", "/login.jsp", "/assets/**", "/favicon.ico", "/404.jsp", "/500.jsp", "/forget.jsp", "/TAYCoffeeRedeem.jsp","/DataCenter/**","/WeChatMini/**"

		};

		//快速放行
		if (checkQuickPass(URLS, requestURI)) {
//			 log.info("[GeneralAuthCheck] [PASS] " + requestURI + " " + request.getRemoteAddr());
			filterChain.doFilter(request, response);
			return;
		}

		//非快速放行的进一步处理
		if (!request.getMethod().equals("OPTIONS")) {
			// 从Cookie提取AuthToken并判断AuthToken是否有效
			Cookie[] cookies = request.getCookies();
			if (cookies == null) {
				//不包含Cookie 拒绝NONE
				log.info("[GeneralAuthCheck] [NONE] " + requestURI + " " + request.getRemoteAddr());
				response.sendRedirect(TARGET_URL);
				return;
			} else {
				for (Cookie cookie : cookies) {
					if (cookie.getName().equals("AuthToken")) {
						JSONObject TokenUser = JSON.parseObject(JWTUtil.getTokenUser(cookie.getValue()));
						if (TokenUser.getString("ReturnCode").equals("INVALID")) {
							//Token无效 拒绝DENIED
							log.info("[GeneralAuthCheck] [DENIED] " + requestURI + " " + request.getRemoteAddr());
							Cookie newcookie = new Cookie("AuthToken", null);
							newcookie.setMaxAge(0);
							response.addCookie(newcookie);
							response.sendRedirect(TARGET_URL);
							return;
						} else {
							//TOKEN有效期在5分钟以内的，自动签发新TOKEN
							if ((TokenUser.getLong("exp")*1000) < (System.currentTimeMillis() + 5 * 60 * 1000)) {
								log.info("[GeneralAuthCheck] [TOKEN_RENEW] " + requestURI + " " + request.getRemoteAddr());
								Cookie newcookie = new Cookie("AuthToken", JWTUtil.GenerateJWT(TokenUser.getString("sysID")));
								response.addCookie(newcookie);
							} else {
								log.debug("[GeneralAuthCheck] [TOKEN] " + requestURI + " " + request.getRemoteAddr());
							}
							filterChain.doFilter(request, response);
							return;
						}
					}
				}
				//未携带TOKEN
				log.debug("[GeneralAuthCheck] [NONE] " + requestURI + " " + request.getRemoteAddr());
				response.sendRedirect(TARGET_URL);
				return;
			}

			/*
			 * String token = request.getHeader("AuthToken"); if
			 * (!StringUtils.hasText(token)) { token = request.getParameter("AuthToken"); }
			 * if (StringUtils.hasText(token)) {
			 * 
			 * if(AuthTokenValidCheck(token) == 1) { return 1; } else { return 0; } // //
			 * 判断token有效性 // loginUserId = getLoginUserId(token); // if
			 * (StringUtil.hasText(loginUserId)) { // setLoginUserId(token, loginUserId); //
			 * chain.doFilter(request, response); // } else { //
			 * response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED); // PrintWriter
			 * writer = response.getWriter(); // writer.print("no access"); // return; // }
			 * } else { return 0; //
			 * response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED); // PrintWriter
			 * writer = response.getWriter(); // writer.print("no access"); // return; }
			 */
		}
	}

	// 检查是否快速放行
	public boolean checkQuickPass(String[] urls, String requestURI) {
		if(requestURI.equals("/DCYD/") ||  requestURI.equals("/"))
		{
			return true;
		}
		for (String url : urls) {
			boolean match = PATH_MATCHER.match(url, requestURI);
			if (match == true) {
				return true;
			}
		}
		return false;
	}

}
