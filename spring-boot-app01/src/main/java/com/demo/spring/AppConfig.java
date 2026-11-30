package com.demo.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@ComponentScan(basePackages = "com.demo.spring")
@Configuration
public class AppConfig {

	@Bean
	@Profile("sms")
	public Notification smsBean() {
		return new SmsNotification();
	}
}
