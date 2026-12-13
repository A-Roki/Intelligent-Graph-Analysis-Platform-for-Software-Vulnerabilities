package entity;

public class Log_login {

    private int logID;
    private String sysID;
    private String sysName;
    private String sysOrg;
    private String sysDept;
    private String logTime;
    private String logIP;
    private String sysPhone;
    private int log_type;
    private int success;
    
    
	public int getSuccess() {
		return success;
	}
	public void setSuccess(int success) {
		this.success = success;
	}
	public String getSysOrg() {
		return sysOrg;
	}
	public void setSysOrg(String sysOrg) {
		this.sysOrg = sysOrg;
	}
	public int getLogID() {
		return logID;
	}
	public void setLogID(int logID) {
		this.logID = logID;
	}
	public String getSysID() {
		return sysID;
	}
	public void setSysID(String sysID) {
		this.sysID = sysID;
	}
	public String getSysName() {
		return sysName;
	}
	public void setSysName(String sysName) {
		this.sysName = sysName;
	}
	public String getSysDept() {
		return sysDept;
	}
	public void setSysDept(String sysDept) {
		this.sysDept = sysDept;
	}
	public String getLogTime() {
		return logTime;
	}
	public void setLogTime(String logTime) {
		this.logTime = logTime;
	}
	public String getLogIP() {
		return logIP;
	}
	public void setLogIP(String logIP) {
		this.logIP = logIP;
	}
	public String getSysPhone() {
		return sysPhone;
	}
	public void setSysPhone(String sysPhone) {
		this.sysPhone = sysPhone;
	}
	public int getLog_type() {
		return log_type;
	}
	public void setLog_type(int log_type) {
		this.log_type = log_type;
	}
    
}
