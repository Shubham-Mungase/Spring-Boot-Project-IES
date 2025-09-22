package com.admin.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admin.entity.PlanEntity;
import com.admin.service.PlanService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/plan")
public class PlanRestController {
	
	@Autowired
	private PlanService planService;
	@PostMapping("/save")
	public ResponseEntity<?> savePlan(@RequestBody PlanEntity entity)
	{
		PlanEntity savePlan = planService.savePlan(entity);
		if(savePlan.getId()!=null)
			return ResponseEntity.status(HttpStatus.CREATED).body("New Plan is created");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Unable to create plan");
		
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getPlan(@PathVariable Integer id) {
	    try {
	        PlanEntity plan = planService.getPlan(id);
	        if (plan != null) {
	            return ResponseEntity.ok(plan); 
	        } else {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                                 .body("Plan not found with ID: " + id);
	        }
	    } catch (Exception e) {
	        // Optional: Log the exception
	        e.printStackTrace();

	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                             .body("An error occurred while fetching the plan.");
	    }
	}
	@GetMapping("/all-plans")
	public ResponseEntity<?> getAllPlans()
	{
		List<PlanEntity> allPlans = planService.getAllPlans();
		if(allPlans!=null)
			return ResponseEntity.status(HttpStatus.FOUND).body(allPlans);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No plans are available");
	}
	@PutMapping("/update-plan/{id}")
	public ResponseEntity<?>  updatePlan(@RequestBody PlanEntity entity,@PathVariable Integer id)
	{
		PlanEntity updatedPlan = planService.updatePlan(entity, id);
		if(updatedPlan!=null)
			return ResponseEntity.status(HttpStatus.ACCEPTED).body(updatedPlan);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Plan Not found");
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deletePlan(@PathVariable Integer id)
	{
		boolean deletePlan = planService.deletePlan(id);
		if(deletePlan)
			return ResponseEntity.status(HttpStatus.OK).body("Plan Deleted Succsessfully");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Plan Not found");
		
	}

}
