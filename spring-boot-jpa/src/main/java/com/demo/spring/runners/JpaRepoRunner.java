package com.demo.spring.runners;

import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.demo.spring.EmpRepository;
import com.demo.spring.entities.Emp;

//@Component
public class JpaRepoRunner implements CommandLineRunner {

	private EmpRepository empRepository;
	
	
	public JpaRepoRunner(EmpRepository empRepository) {
		this.empRepository = empRepository;
	}


	@Override
	public void run(String... args) throws Exception {
		
		//empRepository.findAll().forEach(System.out::println);
		
		//Optional<Emp> empOp=empRepository.findById(104);
		empRepository.findAllByCity("hyderabad").forEach(System.out::println);

	}

}
