package entity;

public class AnalyzeResponse {
	String resultCode;
	String errorMessage;
	String picPath;
	
	public String getPicPath() {
		return picPath;
	}
	public void setPicPath(String picPath) {
		this.picPath = picPath;
	}
	public String getResultCode() {
		return resultCode;
	}
	public void setResultCode(String resultCode) {
		this.resultCode = resultCode;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	
	@Override
	public String toString() {
		return "AnalyzeResponse [resultCode=" + resultCode + ", errorMessage=" + errorMessage + ", picPath=" + picPath
				+ "]";
	}
}
