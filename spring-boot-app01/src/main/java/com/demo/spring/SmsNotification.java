package com.demo.spring;

import org.springframework.beans.factory.annotation.Value;


public class SmsNotification implements Notification {

	@Value("${sms.message}")
	private String message;
	
	@Override
	public void sendMessage() {
		System.out.println(message);

	}

}
