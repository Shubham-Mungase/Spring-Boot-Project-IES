package com.shubham.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.shubham.request.LoginRequest;
import com.shubham.request.PwdChangRequest;
import com.shubham.request.SignUpRequest;
import com.shubham.response.LoginResponse;
import com.shubham.response.SignUpResponse;
import com.shubham.service.UserService;

@RestController
public class UserInfoRestController {

	@Autowired
	private UserService service;
	
	@PostMapping("/user")
	public ResponseEntity<SignUpResponse> userRegistration(@RequestBody SignUpRequest request)
	{
		SignUpResponse saveUser = service.saveUser(request);
		if(saveUser.getSuccessMsg()!=null)
		{
			return ResponseEntity.status(HttpStatus.OK).body(saveUser);
		}
		else
		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(saveUser);
		}
	}
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> userLogin(@RequestBody LoginRequest request)
	{
		LoginResponse userLogin = service.userLogin(request);
		if(userLogin.isValidLogin())
		{
			return ResponseEntity.status(HttpStatus.OK).body(userLogin);
		}
		else
		{
			return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(userLogin);
		}
	}
	
	@GetMapping("/recover-pwd/{email}")
	public ResponseEntity<?> recoverPassword(@PathVariable String email)
	{
		boolean recoverPwd = service.recoverPwd(email);
		if(recoverPwd)
		{
			return new ResponseEntity<>("Password Sent To Your Email",HttpStatus.OK);
		}
		return ResponseEntity.status(HttpStatus.OK).body("Password Sent To Your Email");
		
	}
	@PutMapping("/change-pwd")
	public ResponseEntity<LoginResponse> pwdChanged(@RequestBody PwdChangRequest changRequest)
	{
		LoginResponse updatePwd = service.updatePwd(changRequest);
		if(updatePwd.isPwdChanged())
		{
			return ResponseEntity.ok(updatePwd);
		}
		else
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(updatePwd);
		}
	}
}
