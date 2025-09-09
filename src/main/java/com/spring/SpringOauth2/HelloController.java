package com.spring.SpringOauth2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	
	
	@GetMapping("/")
	public String greeting()
	{
		return "Hey!,Welcome to Kushagra's Auth";
	}

}
