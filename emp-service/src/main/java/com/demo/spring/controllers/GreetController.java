package com.demo.spring.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {

	Logger logger=LoggerFactory.getLogger(this.getClass().getName());
	
	@GetMapping(path="greet/{username}", produces = MediaType.TEXT_PLAIN_VALUE)
	public ResponseEntity<String> greeter(@PathVariable("username") String name) {
		logger.info("invoked greeter controller method...");
		return ResponseEntity.ok(name+", Welcome to Spring REST");
	}
}
