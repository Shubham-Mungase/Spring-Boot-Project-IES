package com.shubham.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shubham.entity.UserInfoEntity;



public interface UserInfoRepository extends JpaRepository<UserInfoEntity, Integer> {

	public UserInfoEntity findByEmailAndPwd(String email, String pwd);
	public UserInfoEntity findByEmail(String email);
}
