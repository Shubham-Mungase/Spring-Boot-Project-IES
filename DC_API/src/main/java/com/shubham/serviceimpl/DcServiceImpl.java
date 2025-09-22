package com.shubham.serviceimpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.shubham.bindings.Education;
import com.shubham.bindings.Income;
import com.shubham.bindings.Kids;
import com.shubham.bindings.PlanSelection;
import com.shubham.bindings.Summary;
import com.shubham.entity.PlanMasterEntity;
import com.shubham.repository.PlanMasterRepository;
import com.shubham.service.DcService;
@Service
public class DcServiceImpl implements DcService {

	private PlanMasterRepository masterRepository;
	@Override
	public Map<Integer, String> getAllPlans() {
		List<PlanMasterEntity> all = masterRepository.findAll();
		Map<Integer, String> planMap=new HashMap<>();
//		for(PlanMasterEntity entity:all)
//		{
//			planMap.put(entity., null)
//		}
		return null;
	}

	@Override
	public boolean updatePlanSelection(PlanSelection planSelection) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean saveEducation(Education education) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean saveKids(Kids kids) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean saveIncome(Income income) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<Summary> getSummary(Integer caseNo) {
		// TODO Auto-generated method stub
		return null;
	}

}
