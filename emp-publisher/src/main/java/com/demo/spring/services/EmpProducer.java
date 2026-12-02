package com.demo.spring.services;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

import com.demo.spring.model.Emp;

import tools.jackson.databind.ObjectMapper;

@Service
public class EmpProducer {

	private ObjectMapper objectMapper;
	private JmsTemplate jmsTemplate;

	public EmpProducer(ObjectMapper objectMapper, JmsTemplate jmsTemplate) {
		this.objectMapper = objectMapper;
		this.jmsTemplate = jmsTemplate;
	}

	public void sendEmpData(Emp e) {
		try {
			String empJson = objectMapper.writeValueAsString(e);
			jmsTemplate.convertAndSend("employee.queue1", empJson);

		} catch (Exception ex) {
			throw new RuntimeException("Unable to Publish emp");

		}
	}
}
