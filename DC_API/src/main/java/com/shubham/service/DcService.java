package com.shubham.service;

import java.util.List;
import java.util.Map;

import com.shubham.bindings.Education;
import com.shubham.bindings.Income;
import com.shubham.bindings.Kids;
import com.shubham.bindings.PlanSelection;
import com.shubham.bindings.Summary;

public interface DcService {
	public Map<Integer, String> getAllPlans();
	public boolean updatePlanSelection(PlanSelection planSelection);
	public boolean saveEducation(Education education);
	public boolean saveKids(Kids kid);
	public boolean saveIncome(Income income);
	public List<Summary>getSummary(Integer caseNo);
}
