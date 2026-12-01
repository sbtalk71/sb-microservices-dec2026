package com.demo.spring.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {

	Logger logger=LoggerFactory.getLogger(this.getClass().getName());
	
	@GetMapping(path="greet", produces = MediaType.TEXT_PLAIN_VALUE)
	public String greeter() {
		logger.info("invoked greeter controller method...");
		return "Welcome to Spring REST";
	}
}
