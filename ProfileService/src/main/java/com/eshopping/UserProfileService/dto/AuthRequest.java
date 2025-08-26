package com.eshopping.UserProfileService.dto;

public class AuthRequest {
    private String emailId;
    private String password;
    
    
    public AuthRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
	public AuthRequest(String emailId, String password) {
		super();
		this.emailId = emailId;
		this.password = password;
	}


	// Getters and Setters
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	@Override
	public String toString() {
		return "AuthRequest [email=" + emailId + ", password=" + password + "]";
	}  
    
}
