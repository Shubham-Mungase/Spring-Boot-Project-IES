package com.admin.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.admin.entity.PlanEntity;
import com.admin.repository.PlanRepository;
import com.admin.service.PlanService;
@Service
public class PlanServiceImpl implements PlanService {

	@Autowired
	private PlanRepository planRepository;
	
	@Override
	public PlanEntity savePlan(PlanEntity entity) {
		return planRepository.save(entity);
	}

	@Override
	public PlanEntity getPlan(Integer id) {
		return planRepository.findById(id).get();
	}

	@Override
	public List<PlanEntity> getAllPlans() {
		// TODO Auto-generated method stub
		return planRepository.findAll();
	}

	@Override
	public PlanEntity updatePlan(PlanEntity entity,Integer id) {
		Optional<PlanEntity> existPlan = planRepository.findById(id);
		if(existPlan.isPresent())
		{
			PlanEntity existingPlan = existPlan.get();
			existingPlan.setName(entity.getName());
			existingPlan.setStartDate(entity.getStartDate());
			existingPlan.setEndDate(entity.getEndDate());
			return planRepository.save(existingPlan);
		}
		return null;
		
		
	}

	@Override
	public boolean deletePlan(Integer id) {
		if(planRepository.existsById(id))
		{planRepository.deleteById(id);
		return true;
		}
		return false;
		
	}

	

}
