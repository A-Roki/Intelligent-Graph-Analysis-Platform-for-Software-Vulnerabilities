package slice;

import java.io.*;
import java.util.UUID;

public class ClassifyFileOfProject {
	public static void del(String sourcePath, String storePath) {
        File file = new File(sourcePath);
        File[] fs = file.listFiles();
        for (File f : fs) {
            if (f.isDirectory() && !"__MACOSX".equals(f.getName())) {
                del(f.getAbsolutePath(), storePath);
            }

            if (f.isFile() && f.toString().endsWith(".c")) {
//                String store = storePath + "\\" + UUID.randomUUID() + ".c";	//原本有这行
                String store = storePath + "\\" + f.getName();
                try {
                	if (!new File(storePath).exists()) {
                        new File(storePath).mkdirs();
                    }
                    if (!new File(store).exists()) {
                        new File(store).createNewFile();
                    }

                    FileReader fr = new FileReader(f);
                    BufferedReader br = new BufferedReader(fr);
                    
                    FileWriter fw = new FileWriter(new File(store));
                    BufferedWriter bw = new BufferedWriter(fw);

                    String in;
                    while ((in = br.readLine()) != null) {
                        bw.write(in + "\n");
                        bw.flush();
                    }
                } catch(Exception e) {
                	e.printStackTrace();
                }
            } else if (f.isFile() && f.toString().endsWith(".cpp")) {
//                String store = storePath + "\\" + UUID.randomUUID() + ".cpp";		//原本有这行
            	String store = storePath + "\\" + f.getName();
                try {
                	if (!new File(storePath).exists()) {
                        new File(storePath).mkdirs();
                    }
                    if (!new File(store).exists()) {
                        new File(store).createNewFile();
                    }

                    FileReader fr = new FileReader(f);
                    BufferedReader br = new BufferedReader(fr);
                    
                    FileWriter fw = new FileWriter(new File(store));
                    BufferedWriter bw = new BufferedWriter(fw);

                    String in;
                    while ((in = br.readLine()) != null) {
                        bw.write(in + "\n");
                        bw.flush();
                    }
                } catch(Exception e) {
                	e.printStackTrace();
                }
            }
        }
        System.out.println("extract all the C file over");
    }

    public static void main(String[] args) {
        //.c
        String sourcePath = "C:\\preprocess\\sardTestCases";
        String storePath = "C:\\preprocess\\sardTestCases\\0source";
        try {
            ClassifyFileOfProject.del(sourcePath, storePath);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
