package com.example.SpringDoc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SpringDocApplication {

	@GetMapping("/get")
	public String getMessage()
	{
		return "Welcome to SpringBoot Docker Services";
	}
	
	
	public static void main(String[] args) {
		SpringApplication.run(SpringDocApplication.class, args);
	}

}
