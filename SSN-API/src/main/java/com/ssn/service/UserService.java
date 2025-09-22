package com.ssn.service;
import org.springframework.stereotype.Service;

import com.ssn.binding.UserInputs;

@Service
public class UserService {
	
	
	public String getUser(Long inputs)
	{
		String city = getCity(inputs);
		System.out.println(city);
		return city;
	}
	public String getCity(Long ssnNumber)
	{
		char string = ssnNumber.toString().charAt(0);
		switch (string) {
	    case '1':
	        return "New York";
	    case '2':
	        return "Los Angeles";
	    case '3':
	        return "Chicago";
	    case '4':
	        return "Houston";
	    case '5':
	        return "Phoenix";
	    case '6':
	        return "Philadelphia";
	    case '7':
	        return "San Antonio";
	    default:
	        return "Unknown City";
	}

	}

}
