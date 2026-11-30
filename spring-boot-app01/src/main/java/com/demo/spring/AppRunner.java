package com.demo.spring;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AppRunner implements CommandLineRunner {

	private Order order;
	
	public AppRunner(Order order) {
		this.order = order;
	}

	@Override
	public void run(String... args) throws Exception {
		
		order.sendConfirmation();

	}

}
