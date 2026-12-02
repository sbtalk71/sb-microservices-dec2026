package com.demo.spring;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring.model.Emp;
import com.demo.spring.services.EmpProducer;

@RestController
public class EmpPublishController {

	private EmpProducer empProducer;

	public EmpPublishController(EmpProducer empProducer) {
		this.empProducer = empProducer;
	}
	
	@PostMapping(path="/send", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
	public ResponseEntity<String> sendEmp(@RequestBody Emp e){
		empProducer.sendEmpData(e);
		return ResponseEntity.ok("Message Sent..");
	}
}
