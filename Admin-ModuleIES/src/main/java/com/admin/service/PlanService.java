package com.admin.service;

import java.util.List;

import com.admin.entity.PlanEntity;

public interface PlanService {
	
	public PlanEntity savePlan(PlanEntity entity);
	public PlanEntity getPlan(Integer id);
	public List<PlanEntity> getAllPlans();
	public PlanEntity updatePlan(PlanEntity entity,Integer id);
	public boolean deletePlan(Integer id);
	

}
