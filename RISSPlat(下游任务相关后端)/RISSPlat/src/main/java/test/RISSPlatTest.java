package test;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

import org.junit.Test;

import dao.RISSPlatDao;
import dao.RISSPlatDaoImpl;
import slice.AST_extract;
import slice.ClassifyFileOfProject;

public class RISSPlatTest {
	@Test
	public void testLLM() {
		RISSPlatDao dao = new RISSPlatDaoImpl();
		dao.processByLLM("E:/ForRISS/CodeVulDetect/2ad47ff0-2d02-4c2a-99dc-bda88ce85e93/20231218.c", "2ad47ff0-2d02-4c2a-99dc-bda88ce85e93", "gpt-4-1106-preview");
	}
	public void test1() {
//		ClassifyFileOfProject.del("E:\\FFMpeg", "E:\\WYTest\\temp");
		
		AST_extract t = new AST_extract();
		t.AST_MySclice("E:\\WYTest\\temp", "E:\\WYTest\\slice", 0, 10);
	}
	
	public void simcompTest() {
		Runtime runTime = Runtime.getRuntime();
		String command = "cmd /c python E:\\simcomp.py";
//		String command = "cmd /c python E:\\calc.py";
		String line;
		String msg = "";
		try {
			ProcessBuilder builder = new ProcessBuilder("python", "E:\\calc.py");
//			builder.directory(new File("C:\\Users\\Administrator\\AppData\\Local\\Programs\\Python\\Python39"));
			builder.redirectErrorStream(true);
			Process process = builder.start();
//			Process process = runTime.exec(command);
			BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
			BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream()));	
			
			line = reader.readLine();
			System.out.println(line);
//			while (true) {
//				line = reader.readLine();
//				if (line == null) {
//					break;
//				}
//				System.out.println(line);
//				if (line.contains("提示")) {
//					System.out.println("提示性的文字~~~");
//					writer.write("64, 34, 25, 12, 22, 11, 90");
//					writer.write("\n");
//					writer.flush();
//				}	
//				if (line.contains("[")) {
//					System.out.println("[~~~");
//					return;
//				}
//			}
			
			while ((line = reader.readLine()) != null) {
				msg += line;
			}
			System.out.println(msg);
		} catch(Exception e) {
			e.printStackTrace();
		}
				
	}
	
	public void test() {
		ProcessBuilder pb = new ProcessBuilder("python", "E:\\simcomp.py");
//		Map<String, String> env = pb.environment();
//		env.put("LANG", "en_US.UTF-8");
//		env.put("LC_ALL", "en_US.UTF-8");
	    try {
	        Process p = pb.start();
	        OutputStream os = p.getOutputStream();
	        InputStream is = p.getInputStream();
	        BufferedReader br = new BufferedReader(new InputStreamReader(is));
	        String line;
	        while ((line = br.readLine()) != null) {
	            if (line.contains("enter")) {
	                String input = "10, 2, 100, 9";
	                os.write((input + "\n").getBytes());
	                os.flush();
	            } else {
	                System.out.println(line);
	            }
	        }
	        p.waitFor();
	        System.out.println("Python script executed successfully.");
	    } catch (IOException | InterruptedException e) {
	        e.printStackTrace();
	    }
	}
}
