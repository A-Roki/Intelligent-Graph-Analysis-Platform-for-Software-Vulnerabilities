package entity;

public class User {
    private String sysID;
    private String pwd;
    private String sysPhone;
    private int sysType;
    private String sysName;
    private int LinkedOrg1;
    private int LinkedOrg2;
    private int belongto;
    private String sysOrg;
    private String sysDept;
    private int sysAva;
    private String wechatID;
    private String headPic;
    private String regTime;
    
    //以下非数据库属性
    private String latestS;
    private String v1;
    
	public String getRegTime() {
		return regTime;
	}
	public void setRegTime(String regTime) {
		this.regTime = regTime;
	}
	public String getV1() {
		return v1;
	}
	public void setV1(String v1) {
		this.v1 = v1;
	}
	public String getLatestS() {
		return latestS;
	}
	public void setLatestS(String latestS) {
		this.latestS = latestS;
	}
	public String getSysID() {
		return sysID;
	}
	public void setSysID(String sysID) {
		this.sysID = sysID;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	public String getSysPhone() {
		return sysPhone;
	}
	public void setSysPhone(String sysPhone) {
		this.sysPhone = sysPhone;
	}
	public int getSysType() {
		return sysType;
	}
	public void setSysType(int sysType) {
		this.sysType = sysType;
	}
	public String getSysName() {
		return sysName;
	}
	public void setSysName(String sysName) {
		this.sysName = sysName;
	}
	public int getLinkedOrg1() {
		return LinkedOrg1;
	}
	public void setLinkedOrg1(int linkedOrg1) {
		LinkedOrg1 = linkedOrg1;
	}
	public int getLinkedOrg2() {
		return LinkedOrg2;
	}
	public void setLinkedOrg2(int linkedOrg2) {
		LinkedOrg2 = linkedOrg2;
	}
	public int getBelongto() {
		return belongto;
	}
	public void setBelongto(int belongto) {
		this.belongto = belongto;
	}
	public String getSysOrg() {
		return sysOrg;
	}
	public void setSysOrg(String sysOrg) {
		this.sysOrg = sysOrg;
	}
	public String getSysDept() {
		return sysDept;
	}
	public void setSysDept(String sysDept) {
		this.sysDept = sysDept;
	}
	public int getSysAva() {
		return sysAva;
	}
	public void setSysAva(int sysAva) {
		this.sysAva = sysAva;
	}
	public String getWechatID() {
		return wechatID;
	}
	public void setWechatID(String wechatID) {
		this.wechatID = wechatID;
	}
	public String getHeadPic() {
		return headPic;
	}
	public void setHeadPic(String headPic) {
		this.headPic = headPic;
	}
    
}
