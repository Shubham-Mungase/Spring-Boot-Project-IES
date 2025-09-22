package com.shubham.service;

import com.shubham.request.LoginRequest;
import com.shubham.request.PwdChangRequest;
import com.shubham.request.SignUpRequest;
import com.shubham.response.LoginResponse;
import com.shubham.response.SignUpResponse;

public interface UserService {
	
	public SignUpResponse saveUser(SignUpRequest request);
	public LoginResponse userLogin(LoginRequest request);
	public LoginResponse updatePwd(PwdChangRequest request);
	public boolean recoverPwd(String email);
	

}
