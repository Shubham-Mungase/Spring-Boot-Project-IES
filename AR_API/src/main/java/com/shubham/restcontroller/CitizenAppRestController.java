package com.shubham.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.shubham.bindings.CitizenApp;
import com.shubham.service.CitizenAppService;

@RestController
public class CitizenAppRestController {

	@Autowired
	public CitizenAppService appService;
	
	@PostMapping("/create")
	public ResponseEntity<?> createApplication(@RequestBody CitizenApp app)
	{
		String application = appService.createApplication(app);
		return ResponseEntity.status(HttpStatus.OK).body(application);
	}
	
	@GetMapping("/view/{userId}/{userType}")
	public ResponseEntity<?> viewApplication(@PathVariable Integer userId,@PathVariable String userType)
	{
		List<CitizenApp> citizens = appService.getCitizens(userId, userType);
		if(citizens!=null)
		{
			return ResponseEntity.status(HttpStatus.OK).body(citizens);
		}
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Elements Are Not Present");
	}
}
