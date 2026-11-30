package com.demo.spring;

import org.springframework.stereotype.Component;


public class SmsNotification implements Notification {

	@Override
	public void sendMessage() {
		System.out.println("SMS: Order confirmed..");

	}

}
