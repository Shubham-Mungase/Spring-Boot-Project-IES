package com.shubham.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shubham.bindings.CitizenApp;
import com.shubham.client.SsnClientRequest;
import com.shubham.entity.CitizenAppEntity;
import com.shubham.repository.CitizenAppRepository;
import com.shubham.service.CitizenAppService;

@Service
public class CitizenAppServiceImpl implements CitizenAppService {

	@Autowired
	private CitizenAppRepository appRepo;
	@Autowired
	private SsnClientRequest clientRequest;

	@Override
	public String createApplication(CitizenApp app) {

		// SSn request
		String validateSsn = clientRequest.validateSsn(app.getCitizenSsn());
		if (validateSsn.equalsIgnoreCase("New York") || validateSsn.equalsIgnoreCase("Los Angeles")
				|| validateSsn.equalsIgnoreCase("Chicago") || validateSsn.equalsIgnoreCase("Houston")) {
			// validate user is all-ready present or not
			CitizenAppEntity byCitizenSsn = appRepo.findByCitizenSsn(app.getCitizenSsn());
			if (byCitizenSsn != null) {
				return "Duplicate Application";
			}
			// save it to entity
			CitizenAppEntity appEntity = new CitizenAppEntity();
			BeanUtils.copyProperties(app, appEntity);
			CitizenAppEntity save = appRepo.save(appEntity);
			if (save.getCaseNum() != null) {
				return "Application Registration Successfull";
			} else {
				return "Application Registration Failed";
			}
		} else {
			return "Invalid SSN";
		}

	}

	@Override
	public List<CitizenApp> getCitizens(Integer userId, String userType) {

		List<CitizenAppEntity> allEnitites = null;
		List<CitizenApp> apps = new ArrayList<>();
		if ("admin".equalsIgnoreCase(userType)) {
			allEnitites = appRepo.findAll();
		} else {
			allEnitites = appRepo.findByCreatedBy(userId);
		}
		for (CitizenAppEntity entity : allEnitites) {
			CitizenApp app = new CitizenApp();
			BeanUtils.copyProperties(entity, app);
			apps.add(app);
		}
		return apps;
	}

}
