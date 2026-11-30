package com.demo.spring;

import org.springframework.stereotype.Component;

@Component
public class EmailNotification implements Notification {

	@Override
	public void sendMessage() {
		System.out.println("Mailed: Order confirmed..");

	}

}
