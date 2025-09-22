package com.shubham.response;

public class LoginResponse {
	
	private Integer userId;
	private String name;
	private String userType;
	private boolean isValidLogin;
	private boolean pwdChanged;
	private DashBoradResponse dashBorad;
	
	
	public boolean isValidLogin() {
		return isValidLogin;
	}
	public void setValidLogin(boolean isValidLogin) {
		this.isValidLogin = isValidLogin;
	}
	public boolean isPwdChanged() {
		return pwdChanged;
	}
	public void setPwdChanged(boolean pwdChanged) {
		this.pwdChanged = pwdChanged;
	}
	
	
	
	
	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUserType() {
		return userType;
	}
	public void setUserType(String userType) {
		this.userType = userType;
	}
	public DashBoradResponse getDashBorad() {
		return dashBorad;
	}
	public void setDashBorad(DashBoradResponse dashBorad) {
		this.dashBorad = dashBorad;
	}
	

}
