package entity;

public class Log_general {
	
	private int logID;
    private String fromID;
    private String toID;
    private String log;
    private int type;
    private int state;
    private String logTime;
    private String logIP;
    
    public Log_general()
    {
    	
    }
    
    public Log_general(String fromID, String toID, String log, int type, int state, String logIP)
	{
    	this.fromID = fromID;
    	this.toID = toID;
    	this.log = log;
    	this.type = type;
    	this.state = state;
    	this.logIP = logIP;
	}
    
	public int getLogID() {
		return logID;
	}
	public void setLogID(int logID) {
		this.logID = logID;
	}
	public String getFromID() {
		return fromID;
	}
	public void setFromID(String fromID) {
		this.fromID = fromID;
	}
	public String getToID() {
		return toID;
	}
	public void setToID(String toID) {
		this.toID = toID;
	}
	public String getLog() {
		return log;
	}
	public void setLog(String log) {
		this.log = log;
	}
	public int getType() {
		return type;
	}
	public void setType(int type) {
		this.type = type;
	}
	public int getState() {
		return state;
	}
	public void setState(int state) {
		this.state = state;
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
    
    
}
