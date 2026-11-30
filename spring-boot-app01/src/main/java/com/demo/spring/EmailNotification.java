package com.demo.spring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("email")
public class EmailNotification implements Notification {


	@Value("${email.message}")
	private String message;
	
	@Override
	public void sendMessage() {
		System.out.println(message);

	}

}
