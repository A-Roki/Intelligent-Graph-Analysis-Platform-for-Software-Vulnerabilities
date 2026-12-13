package dao;

public interface RISSPlatDao {
	public void codeAnalyze(String filePath, String uuid);
	
	public void vulDetect(String filePath, String vulDetectID);
	
	public void processByLLM(String filePath, String llmID, String modelName);
}
