package com.shubham.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.shubham.bindings.Education;
import com.shubham.bindings.Income;
import com.shubham.bindings.Kid;
import com.shubham.bindings.Kids;
import com.shubham.bindings.PlanSelection;
import com.shubham.bindings.Summary;
import com.shubham.service.DcService;


@RestController
public class DcRestController {
	
	@Autowired
	private DcService service;
	
	@GetMapping("/all-plans")
	public ResponseEntity<Map<Integer, String>> getAllPlans()
	{
		Map<Integer,String> allPlans = service.getAllPlans();
		if(allPlans!=null)
		{
			return new ResponseEntity<>(allPlans,HttpStatus.OK);
		}
		return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
	
	@PostMapping("education-info")
	public ResponseEntity<String> saveEducationInfo(@RequestBody Education education)
	{
		boolean status = service.saveEducation(education);
		if(status)
		{
			return new ResponseEntity<>("Education Save Success",HttpStatus.OK);
		}
		return new ResponseEntity<>("Education Save Failed",HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@PostMapping("income-info")
	public ResponseEntity<String> saveIncomeInfo(@RequestBody Income income)
	{
		boolean status = service.saveIncome(income);
		if(status)
		{
			return new ResponseEntity<>("Income is saved",HttpStatus.OK);
		}
		return new ResponseEntity<>("Income Failed To Save",HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@PostMapping("kid-info")
	public ResponseEntity<String> saveKidsInfo(@RequestBody Kids  kid)
	{
		boolean status = service.saveKids(kid);
		if(status)
		{
			return new ResponseEntity<>("Kids Saved",HttpStatus.OK);
		}
		return new ResponseEntity<>("Kids Failed To save",HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@PostMapping("/update-plan")
	public ResponseEntity<String> updatePlanSelection(@RequestBody PlanSelection planSelection)
	{
		boolean status = service.updatePlanSelection(planSelection);
		if(status)
		{
			return new ResponseEntity<>("Plan updated",HttpStatus.OK);
		}
		return new ResponseEntity<>("Plan failed to saved",HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@GetMapping("/summary/{caseNo}")
	public ResponseEntity<List<Summary>> updatePlanSelection(@PathVariable Integer caseNo)
	{
		List<Summary> list = service.getSummary(caseNo);
		if(list!=null)
		{
			return new ResponseEntity<>(list,HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
	}
	

}
