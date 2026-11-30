package com.demo.spring.runners;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.demo.spring.repository.EmpJdbcRepositoy;

@Component
public class CrudRunner implements CommandLineRunner {

	private EmpJdbcRepositoy repository;
	
	public CrudRunner(EmpJdbcRepositoy repository) {
		this.repository = repository;
	}

	@Override
	public void run(String... args) throws Exception {
		repository.findAll().forEach(System.out::println);

	}

}
