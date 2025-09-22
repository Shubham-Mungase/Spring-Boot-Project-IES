package com.shubham.serviceimpl;

import java.util.Optional;
import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shubham.entity.UserInfoEntity;
import com.shubham.repository.UserInfoRepository;
import com.shubham.request.LoginRequest;
import com.shubham.request.PwdChangRequest;
import com.shubham.request.SignUpRequest;
import com.shubham.response.DashBoradResponse;
import com.shubham.response.LoginResponse;
import com.shubham.response.SignUpResponse;
import com.shubham.service.UserService;
import com.shubham.utils.EmailUtils;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserInfoRepository userRepo;

	@Autowired
	private EmailUtils emailUtils;

	@Override
	public SignUpResponse saveUser(SignUpRequest request) {
		// TODO Auto-generated method stub
		
		SignUpResponse response=new SignUpResponse();
		
		//validate the email
		UserInfoEntity infoEntity = userRepo.findByEmail(request.getEmail());
		if(infoEntity!=null)
		{
			response.setErrorMsg("Duplicate Email");
			return response;
		}

		// genrate temp password
		String tempPassword = generateTempPassword(6);
		request.setPwd(tempPassword);
		request.setPwdChange(false);

		// save data in db

		UserInfoEntity entity = new UserInfoEntity();
		BeanUtils.copyProperties(request, entity);
		userRepo.save(entity);

		// send the mail
		String to = request.getEmail();
		String subject = "Your IES -> Account Created";
		String body = "Your IES Account Password :" + tempPassword;

		 boolean sendEmail = emailUtils.sendEmail(to, subject, body);
		 if(sendEmail)
		 {
			 response.setSuccessMsg("Registration Successful");
		 }
		 else
		 {
			 response.setErrorMsg("Registration failed");
		 }
		 return response;
	}

	@Override
	public LoginResponse userLogin(LoginRequest request) {

		LoginResponse response = new LoginResponse();
		UserInfoEntity user = userRepo.findByEmailAndPwd(request.getEmail(), request.getPwd());
		System.out.println(user.toString());
		if (user != null) {
			response.setUserId(user.getUserId());
			response.setUserType(user.getUserType());
			response.setName(user.getName());
			if (user.isPwdChange()) {
				// second login
				response.setPwdChanged(true);
				response.setValidLogin(true);

				// set dashbord data

				DashBoradResponse boradResponse = new DashBoradResponse();
				boradResponse.setBenefitAmtTotal(200000l);
				boradResponse.setCitizensAproverdCnt(3000l);
				boradResponse.setCitizensDeniedCnt(2000l);
				boradResponse.setPlansCount(70);

				response.setDashBorad(boradResponse);

			} else {
				// first login
				response.setPwdChanged(false);
				response.setValidLogin(true);
			}
		} 
		
		return response;
	}

	@Override
	public LoginResponse updatePwd(PwdChangRequest request) {

		LoginResponse loginResponse = new LoginResponse();

		Integer userId = request.getUserId();
		Optional<UserInfoEntity> id = userRepo.findById(userId);
		if (id.isPresent()) {

			// update pwd
			UserInfoEntity userInfoEntity = id.get();
			userInfoEntity.setPwd(request.getPwd());
			userInfoEntity.setPwdChange(true);
			userRepo.save(userInfoEntity);

			// login response

			loginResponse.setUserId(userInfoEntity.getUserId());
			loginResponse.setUserType(userInfoEntity.getUserType());
			loginResponse.setValidLogin(true);
			loginResponse.setPwdChanged(true);
			loginResponse.setName(userInfoEntity.getName());

			// dashboard info
			DashBoradResponse boradResponse = new DashBoradResponse();
			boradResponse.setBenefitAmtTotal(200000l);
			boradResponse.setCitizensAproverdCnt(3000l);
			boradResponse.setCitizensDeniedCnt(2000l);
			boradResponse.setPlansCount(70);

			loginResponse.setDashBorad(boradResponse);

		}

		return loginResponse;
	}

	@Override
	public boolean recoverPwd(String email) {

		UserInfoEntity user = userRepo.findByEmail(email);
		if (user == null)
			return false;
		String subject = "IES Recover Pwd";
		String body = "Your Password" + user.getPwd();
		return emailUtils.sendEmail(email, subject, body);

	}

	public String generateTempPassword(int length) {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		StringBuilder password = new StringBuilder();
		Random random = new Random();

		for (int i = 0; i < length; i++) {
			password.append(chars.charAt(random.nextInt(chars.length())));
		}

		return password.toString();
	}

}
