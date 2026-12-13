package web;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.alibaba.fastjson2.JSONObject;

import dao.CodeAnalDao;
import dao.CodeAnalDaoImpl;
import entity.GeneralGetUtil;
import entity.JWTUtil;

/**
 * Servlet implementation class CodeVulDetectionS
 */
@WebServlet("/CodeVulDetectionS")
public class CodeVulDetectionS extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static Logger log = LogManager.getLogger(CodeVulDetectionS.class);
	private static final String ServletName = "CodeVulDetectionS";
	
	// 上传文件存储目录
	private static final String UPLOAD_DIRECTORY = "E:\\ForRISS\\CodeVulDetect\\";
	private static final String VISIT_DIRECTORY = "E:/ForRISS/CodeVulDetect/";
	
	// 上传配置
		private static final int MEMORY_THRESHOLD = 1024 * 1024 * 3; // 3MB
		private static final int MAX_FILE_SIZE = 1024 * 1024 * 55; // 55MB
		private static final int MAX_REQUEST_SIZE = 1024 * 1024 * 56; // 56MB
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
	    	String random_name = "";
	    	JSONObject codeInfo = new JSONObject();
	    	// 判断是否为合格格式
			Boolean Filetype = true;
			String codeID = UUID.randomUUID().toString();
			boolean isMultipart = ServletFileUpload.isMultipartContent(request);
			if (isMultipart) {
				// 配置上传参数
				DiskFileItemFactory factory = new DiskFileItemFactory();
				// 设置内存临界值 - 超过后将产生临时文件并存储于临时目录中
				factory.setSizeThreshold(MEMORY_THRESHOLD);
				// 设置临时存储目录
				factory.setRepository(new File(System.getProperty("java.io.tmpdir")));

				ServletFileUpload upload = new ServletFileUpload(factory);

				// 设置最大文件上传值
				upload.setFileSizeMax(MAX_FILE_SIZE);

				// 设置最大请求值 (包含文件和表单数据)
				upload.setSizeMax(MAX_REQUEST_SIZE);

				// 中文处理
				upload.setHeaderEncoding("UTF-8");

				// 构造临时路径来存储上传的文件
				// 这个路径相对当前应用的目录

				// 如果目录不存在则创建

		        File uploadDir = new File(UPLOAD_DIRECTORY+codeID+"\\");
				if (!uploadDir.exists()) {
					uploadDir.mkdir();
					log.info("["+ServletName+"] 创建新文件夹 "+UPLOAD_DIRECTORY+codeID+"\\");
				}
				
				try {
					// 再处理文件
					// @SuppressWarnings("unchecked")
					List<FileItem> formItems = upload.parseRequest(request);
					System.out.println("上传的List: " + formItems);
					Iterator<FileItem> iter = formItems.iterator();

					while (iter.hasNext()) {
						FileItem item = (FileItem) iter.next();

						// 文件处理
						if (!item.isFormField()) {

							Date date = new Date();
							SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
							String today = formatter.format(date);
							codeInfo.put("codeID", codeID);
							codeInfo.put("sysID", sysID);
							random_name = today;
							codeInfo.put("random_name", random_name);

							// 文件后缀
							String originalFilename = item.getName();
							// 获取最后一个.的位置
							int lastIndexOf = originalFilename.lastIndexOf(".");

							// 检测是否上传文件
							if (lastIndexOf != -1) {
								// 获取文件的后缀名
								String suffix = originalFilename.substring(lastIndexOf);
								if(suffix.equalsIgnoreCase(".c") || suffix.equalsIgnoreCase(".cpp")  || suffix.equalsIgnoreCase(".java")  || suffix.equalsIgnoreCase(".py")  || suffix.equalsIgnoreCase(".js"))
								{
									
								}
								else
								{
									Filetype = false;
								}
								if(Filetype)
								{
									File storeFile = new File(UPLOAD_DIRECTORY +codeID+"\\" + random_name + suffix);
									//保存文件到硬盘
									item.write(storeFile);
									
									codeInfo.put("uploadSrc", VISIT_DIRECTORY +codeID+"/" + random_name + suffix);
									//删除缓存
									item.delete();
								}
							}
						}
						
						//处理其他参数
						else {
							response.setContentType("text/html;charset=utf-8");
							String name = item.getFieldName();
							String value = item.getString("UTF-8");
							
							if("codeName".equals(name))
							{
								codeInfo.put("codeName", value);
							}
						}
					}
				} catch (Exception ex) {
					log.warn("["+ServletName+"] [uploadFile Error] [" + ex.getMessage()+"] "+request.getRemoteAddr());
				}
			}
			
			if(Filetype)
			{
				codeInfo.put("IP", GeneralGetUtil.getIPAddress(request));
				CodeAnalDao tempdao = new CodeAnalDaoImpl();
		    	writer.write(tempdao.CodeVulDetect(codeInfo).toJSONString());
			}
			else
			{
				writer.write("DENIED");
				log.warn("["+ServletName+"] [fileType IS INVALID] " + request.getRemoteAddr());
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
