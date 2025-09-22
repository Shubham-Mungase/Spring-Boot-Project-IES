package com.ssn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SsnApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SsnApiApplication.class, args);
	}

}
