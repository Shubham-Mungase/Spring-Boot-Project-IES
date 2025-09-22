package com.ssn.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.ssn.SsnApiApplication;
import com.ssn.binding.UserInputs;
import com.ssn.service.UserService;

@RestController
public class UserController {


	@Autowired
	private UserService service;

	
	@PostMapping("/ssn/{inputs}")
	public ResponseEntity<?> getCity(@PathVariable Long inputs)
	{
		System.out.println("Hello="+inputs);
		return ResponseEntity.status(HttpStatus.CREATED).body(service.getUser(inputs));
	}
}
