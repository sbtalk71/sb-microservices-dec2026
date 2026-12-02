package com.demo.spring.consumer;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Service;

import com.demo.spring.model.Emp;

import tools.jackson.databind.ObjectMapper;

@Service
public class EmpConsumer {

	private ObjectMapper objectMapper;
	
	
	public EmpConsumer(ObjectMapper objectMapper) {
		this.objectMapper = objectMapper;
	}


	@JmsListener(destination = "employee.queue1")
	public void receiveMessage(String message) {
		
		try {
			System.out.println("Message Recieved : "+message);
			
			Emp emp = objectMapper.readValue(message, Emp.class);
			System.out.println(emp);
		}catch (Exception e) {
			throw e;
		}
	}
	
	
}
