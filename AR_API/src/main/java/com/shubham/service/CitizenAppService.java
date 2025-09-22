package com.shubham.service;

import java.util.List;

import com.shubham.bindings.CitizenApp;

public interface CitizenAppService {

	public String createApplication(CitizenApp app);
	public List<CitizenApp> getCitizens(Integer userId,String userType);
}
