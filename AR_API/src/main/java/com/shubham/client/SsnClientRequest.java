package com.shubham.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "SSN-API")
public interface SsnClientRequest {
	
	@PostMapping("/ssn/{ssn}")
	public String validateSsn(@PathVariable Long ssn);

}
