package dao;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import org.apache.commons.httpclient.DefaultHttpMethodRetryHandler;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.URI;
import org.apache.commons.httpclient.URIException;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.httpclient.params.HttpMethodParams;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import entity.AnalyzeResponse;
import slice.AST_extract;
import slice.ClassifyFileOfProject;
import util.DBUtil;

public class RISSPlatDaoImpl implements RISSPlatDao {
	public String doGet(String url) {
		// 输入流
		InputStream is = null;
		BufferedReader br = null;
		String result = null;
		// 创建httpClient实例
		HttpClient httpClient = new HttpClient();
		// 设置http连接主机服务超时时间：15000毫秒
		// 先获取连接管理器对象，再获取参数对象,再进行参数的赋值
		httpClient.getHttpConnectionManager().getParams().setConnectionTimeout(15000);
		// 创建一个Get方法实例对象
		GetMethod getMethod = new GetMethod(url);
		// 设置get请求超时为60000毫秒
		getMethod.getParams().setParameter(HttpMethodParams.SO_TIMEOUT, 60000);
		// 设置请求重试机制，默认重试次数：3次，参数设置为true，重试机制可用，false相反
		getMethod.getParams().setParameter(HttpMethodParams.RETRY_HANDLER, new DefaultHttpMethodRetryHandler(3, true));
		try {
			// 执行Get方法
			int statusCode = httpClient.executeMethod(getMethod);
			// 判断返回码
			if (statusCode != HttpStatus.SC_OK) {
				// 如果状态码返回的不是ok,说明失败了,打印错误信息
				System.err.println("Method faild: " + getMethod.getStatusLine());
			} else {
				// 通过getMethod实例，获取远程的一个输入流
				is = getMethod.getResponseBodyAsStream();
				// 包装输入流
				br = new BufferedReader(new InputStreamReader(is, "UTF-8"));
				StringBuffer sbf = new StringBuffer();
				// 读取封装的输入流
				String temp = null;
				while ((temp = br.readLine()) != null) {
					sbf.append(temp).append("\r\n");
				}
				result = sbf.toString();
			}
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// 关闭资源
			if (null != br) {
				try {
					br.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (null != is) {
				try {
					is.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			// 释放连接
			getMethod.releaseConnection();
		}
		return result;
	}

	public void codeAnalyze(final String filePath, String uuid) {
		Connection conn = DBUtil.getConnection();
		String sql = "UPDATE rissplat.code_anal SET finalSrc = ?, finalTime = CURRENT_TIMESTAMP, state =  ?, result = ?, cpgJsonSrc = ?, funcNameSrc = ? WHERE codeID = ?;";
		String baseSrc = "E:/ForRISS/CodeAnal/FinalFile/";
		String baseSrc2 = "E:\\ForRISS\\CodeAnal\\FinalFile\\";
		AnalyzeResponse analyzeResponse = new AnalyzeResponse();
		analyzeResponse.setResultCode("FAIL");
		PreparedStatement prep;
		try {
			prep = conn.prepareStatement(sql);
			try {
				Runtime runTime = Runtime.getRuntime();
				Process process = null;
				InputStreamReader inputStreamReader = null;
				BufferedReader errorStream = null;
				String msg = "";
				String line;

//				String uuid = UUID.randomUUID().toString().replace("-", "_");
				String joernDir = "cd C:/joern-cli";
				String joernParse = "joern-parse " + filePath + " -o " + baseSrc + "cpgBin/" + uuid + "MYCPG.bin";
				String joernExport = "joern-export " + baseSrc + "cpgBin/" + uuid + "MYCPG.bin" + " --repr cpg14 --out "
						+ baseSrc + "outDir/outdir" + uuid;
//				String cpg2Pic = "dot -Tpng -o E:\\ForRISS\\codeAnal\\FinalFile\\picture\\" + uuid
//						+ ".png E:\\ForRISS\\codeAnal\\FinalFile\\outDir\\outdir" + uuid + "/0-cpg.dot";

				// C4比赛改回只用第一个dot生成大图
				String cpg2FullPng = "dot -Tsvg -o E:\\ForRISS\\codeAnal\\FinalFile\\picture\\" + uuid
						+ ".svg E:\\ForRISS\\codeAnal\\FinalFile\\outDir\\outdir" + uuid + "/0-cpg.dot";
//				String cpg2FullPng = "type " + baseSrc2 + "outDir\\outdir" + uuid
//						+ "\\*.dot | gvpack -u | dot -Tsvg -o " + baseSrc2 + "picture\\" + uuid
//						+ ".svg";
				String myCpgProcess = "joern --script myCpgProcess.sc --params \"cpgFile=" + baseSrc + "cpgBin/" + uuid
						+ "MYCPG.bin,outFile1=" + baseSrc + "functionName/" + uuid + ".txt,outFile2=" + baseSrc
						+ "cpgJson/" + uuid + ".json\"";
				String command = "cmd /c " + joernDir + " & " + joernParse + " & " + joernExport + " & " + myCpgProcess
						+ " & " + cpg2FullPng;
				process = runTime.exec(command);
				inputStreamReader = new InputStreamReader(process.getErrorStream());
				errorStream = new BufferedReader(inputStreamReader);
				// 标准输入流（必须写在 waitFor 之前）打印命令行进度用
//				String inStr = consumeInputStream(process.getInputStream());
				// 标准错误流（必须写在 waitFor 之前）
//			    String errStr = consumeInputStream(process.getErrorStream());

//				int retCode = process.waitFor();	//执行成功为0
				// 读取命令的执行结果
				while ((line = errorStream.readLine()) != null) {
					msg += line;
				}
				if (!msg.contains("Fail") && !(msg.contains("syntax error"))) {
//					analyzeResponse.setResultCode("SUCCESS");
//					analyzeResponse.setPicPath("C:/RISSPlatform/codeAnalyze/picture/" + uuid + ".png");
//					result = JSONObject.toJSONString(analyzeResponse);
//					System.out.println("####" + msg);
					prep.setString(1, "https://rissplat.dingdang.tech/AnalDataBunch/picture/" + uuid + ".svg");
					prep.setInt(2, 1);
					prep.setString(3, "");
					prep.setString(4, "https://rissplat.dingdang.tech/AnalDataBunch/cpgJson/" + uuid + ".json");
					prep.setString(5, "https://rissplat.dingdang.tech/AnalDataBunch/functionName/" + uuid + ".txt");
					prep.setString(6, uuid);
					prep.executeUpdate();
				} else if (msg.contains("syntax error")) {
//					analyzeResponse.setErrorMessage(msg);
//					result = JSONObject.toJSONString(analyzeResponse);
					prep.setString(1, "");
					prep.setInt(2, -1);
					prep.setString(3, "{\"errorShow\":\"出现语法错误，代码分析失败\"}");
					prep.setString(4, "");
					prep.setString(5, "");
					prep.setString(6, uuid);
					prep.executeUpdate();
				} else {
//					analyzeResponse.setErrorMessage(msg);
//					result = JSONObject.toJSONString(analyzeResponse);
					System.out.println("!!!!" + msg);
					prep.setString(1, "");
					prep.setInt(2, -1);
					prep.setString(3, "{\"errorShow\":" + msg + "}");
					prep.setString(4, "");
					prep.setString(5, "");
					prep.setString(6, uuid);
					prep.executeUpdate();
				}
				if (errorStream != null) {
					errorStream.close();
				}
				if (inputStreamReader != null) {
					inputStreamReader.close();
				}
				if (process != null) {
					process.destroy();
				}
			} catch (Exception e) {
//				analyzeResponse.setErrorMessage(e.toString());
//				result = JSONObject.toJSONString(analyzeResponse);
				System.out.println("@@@@" + e.toString());
				prep.setString(1, "");
				prep.setInt(2, -1);
				prep.setString(3, "{\"errorShow\":" + e.toString() + "}");
				prep.setString(4, "");
				prep.setString(5, "");
				prep.setString(6, uuid);
				prep.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}
	}

	/**
	 * 消费inputstream，并返回
	 * 
	 * @throws IOException
	 */
	public static String consumeInputStream(InputStream is) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(is));
		String s;
		StringBuilder sb = new StringBuilder();
		while ((s = br.readLine()) != null) {
			System.out.println(s);
			sb.append(s);
		}
		return sb.toString();
	}

	public void vulDetectSclice(String sourcePath, String tempCodePath, String slicePath) {
		// 提取项目内所有.c文件并汇总到tempCodePath文件夹中供后续切片
		ClassifyFileOfProject.del(sourcePath, tempCodePath);
		AST_extract ast_extract = new AST_extract();
		ast_extract.AST_MySclice(tempCodePath, slicePath, 0, 10);
	}

	/**
	 * 解压目录下的zip文件到指定目录
	 *
	 * @param path 压缩包路径
	 * @throws Exception
	 */
	public String unzipFile(String path) {
		// 解压到当前目录
		String destDirPath = path.replace(".zip", "");
		File destDir = new File(destDirPath);
		if (!destDir.exists()) {
			destDir.mkdir();
		}
		// 检查源文件是否存在
		File resourceDir = new File(path);
		if (!resourceDir.exists()) {
			System.out.println("源目标路径：[" + path + "] 不存在...");
			return "源目标路径：[" + path + "] 不存在...";
		}

		/********** 注释掉的部分：解压目录下所有的zip文件，目前只需要解压单个zip所以做了修改 ************/
//		File[] resourceFiles = resourceDir.listFiles();
//		for (File file : resourceFiles) {
//			if (file.getName().endsWith("zip")) {
//				String zipPath = path + File.separator + file.getName();
		String zipPath = path;
		File srcFile = new File(zipPath);
		// 开始解压
		ZipFile zipFile = null;
		try {
			zipFile = new ZipFile(srcFile, Charset.forName("GBK"));
			Enumeration<?> entries = zipFile.entries();
			while (entries.hasMoreElements()) {
				ZipEntry entry = (ZipEntry) entries.nextElement();
				// 如果是文件夹，就创建个文件夹
				if (entry.isDirectory()) {
					String dirPath = destDirPath + "/" + entry.getName();
					File dir = new File(dirPath);
					dir.mkdirs();
				} else {
					// 如果是文件，就先创建一个文件，然后用io流把内容copy过去
					File targetFile = new File(destDirPath + "/" + entry.getName());
					// 保证这个文件的父文件夹必须要存在
					if (!targetFile.getParentFile().exists()) {
						targetFile.getParentFile().mkdirs();
					}
					targetFile.createNewFile();
					// 将压缩文件内容写入到这个文件中
					InputStream is = zipFile.getInputStream(entry);
					FileOutputStream fos = new FileOutputStream(targetFile);
					int len;
					int BUFFER_SIZE = 1024;
					byte[] buf = new byte[BUFFER_SIZE];
					while ((len = is.read(buf)) != -1) {
						fos.write(buf, 0, len);
					}
					// 关流顺序，先打开的后关闭
					fos.close();
					is.close();
				}
			}
		} catch (Exception e) {
			throw new RuntimeException("unzip error from ZipUtils", e);
		} finally {
			if (zipFile != null) {
				try {
					zipFile.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		System.out.println("destDirPath======" + destDirPath);
//			}
//		}
		return destDirPath;
	}

	public void vulDetectCpg(String sliceDir, String detectID) {
		String myurl = "http://127.0.0.1:9701/cppCodeAnalyzer/analyzer?file_path=" + sliceDir + "&vul_detect_id="
				+ detectID;
		URI uri = null;
		try {
			uri = new URI(myurl, false, "utf-8");
		} catch (URIException | NullPointerException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String res = doGet(uri.toString());
		JSONObject jsonObj = JSON.parseObject(res);
		System.out.println(jsonObj);
	}

	public void vulDetect(String filePath, String vulDetectID) {
		Connection conn = DBUtil.getConnection();
		String sql = "UPDATE rissplat.vul_detect SET state = ? WHERE detectID = ?;";
		PreparedStatement prep;
		try {
			prep = conn.prepareStatement(sql);
			prep.setInt(1, 1);
			prep.setString(2, vulDetectID);
			prep.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			DBUtil.close(conn);
		}

		int index_dot = filePath.lastIndexOf(".");
		String suffix = filePath.substring(index_dot).toLowerCase();
		if (".c".equals(suffix) || ".cpp".equals(suffix)) {
			System.out.println("无压缩文件");
		} else if (".zip".equals(suffix)) {
			System.out.println("有压缩文件");
			unzipFile(filePath);
		} else {
			System.out.println("非法文件格式");
		}

		int index_slash = filePath.lastIndexOf("/");

		String preprocessPath = filePath.substring(0, index_slash);
		System.out.println(preprocessPath + " " + index_slash);
		vulDetectSclice(preprocessPath, preprocessPath + "/temp", preprocessPath + "/slice");
		vulDetectCpg(preprocessPath + "/slice", vulDetectID);
	}

	public void processByLLM(String filePath, String llmID, String modelName) {
		String line;
		ProcessBuilder builder = new ProcessBuilder();
//		builder.command("C:\\Users\\Administrator\\anaconda3\\envs\\rissplatGPT\\python", "C:\\GPTAPIFinal.py", "-p",
//				filePath, "-id", llmID, "-m", modelName);
		builder.command("C:\\Users\\Administrator\\anaconda3\\envs\\rissplatGPT\\python", "C:\\main.py", "-p",
				filePath, "-id", llmID, "-m", modelName);
//		builder.command("C:\\Users\\Administrator\\anaconda3\\envs\\rissplatGPT\\python", "C:\\LLMTest.py");

		Process process;
		try {
			process = builder.start();
			InputStream is = process.getInputStream();
			InputStream es = process.getErrorStream();
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(is));
			BufferedReader errorReader = new BufferedReader(new InputStreamReader(es));
			process.waitFor();

			String t = "";
			while ((t = errorReader.readLine()) != null) {
				System.out.println("errorMessage==>" + t);
			}
			errorReader.close();
			
			StringBuilder lineBuilder = new StringBuilder();
			while ((line = inputReader.readLine()) != null) {
				lineBuilder.append(line).append(System.lineSeparator());
			}
			System.out.println(lineBuilder.toString());
			if (inputReader != null) {
				inputReader.close();
			}
			if (process != null) {
				process.destroy();
			}
		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}
//		try {
//			process = builder.start();
//			OutputStream os = process.getOutputStream();
//	        InputStream is = process.getInputStream();
//	        InputStream es = process.getErrorStream();
//	        BufferedReader inputReader = new BufferedReader(new InputStreamReader(is));
//	        BufferedReader errorReader = new BufferedReader(new InputStreamReader(es));
//	        boolean timeLimitNoExceeded = process.waitFor(100000, TimeUnit.MILLISECONDS);
//	        if (!timeLimitNoExceeded) {
//	        	// python运行超时
//	        }
//	        String errorMessage = errorReader.readLine();
//            String t = "";
//            while ((t = errorReader.readLine()) != null) {
//                System.out.println("errorMessage==>" + t);
//            }
//            errorReader.close();
//            if (errorMessage != null) {
//                process.destroy();
//                // python运行报错
//            }
//            
//	        StringBuilder lineBuilder = new StringBuilder();
//            while ((line = inputReader.readLine()) != null) {
//                lineBuilder.append(line).append(System.lineSeparator());
//            }
//            System.out.println(lineBuilder.toString());
//            if (inputReader != null) {
//				inputReader.close();
//			}
//            if (process != null) {
//                process.destroy();
//            }
//		} catch (IOException | InterruptedException e) {
//			e.printStackTrace();
//		}
	}
}

//String command = "cmd /c cd C:\\joern-cli & joern-parse " + "testCode" + " & joern-export --repr cpg14 --out outdir_win & dot -Tpng -o test_win.png outdir_win/0-cpg.dot";
// joern-parse testCode -o cpgbin\mycpg.bin
// joern-export cpgbin\mycpg.bin --repr cpg14 --out myoutdir & dot -Tpng -o
// test_win.png outdir_win/0-cpg.dot
