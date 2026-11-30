package com.demo.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Order {

//	@Autowired
//	@Qualifier("smsNotification")
	private Notification notification;
	
	
	
	public Order( @Qualifier("smsBean") Notification notification) {
	this.notification = notification;
}



	public void sendConfirmation() {
		notification.sendMessage();
	}
}
