package com.admin.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.admin.entity.WorkerEntity;

@FeignClient(value  = "SSN-API")
public interface SsnApi {
	
	@PostMapping("ssn")
	public WorkerEntity getCity(@RequestBody WorkerEntity entity);

}
