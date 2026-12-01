package com.demo.spring.runners;


import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.demo.spring.EmpRepository;
import com.demo.spring.entities.Emp;

@Component
public class PagingAndSortingRepoRunner implements CommandLineRunner {

	private EmpRepository empRepository;
	
	
	public PagingAndSortingRepoRunner(EmpRepository empRepository) {
		this.empRepository = empRepository;
	}


	@Override
	public void run(String... args) throws Exception {
		
		Sort sorter= Sort.by("empName").ascending();
		
		//empRepository.findAll(sorter).forEach(System.out::println);
		
	Pageable page1=	PageRequest.of(0, 5);
	
	empRepository.findAll(page1).forEach(System.out::println);
	
	Pageable page3=	PageRequest.of(2, 5);
	
	empRepository.findAll(page3).forEach(System.out::println);
		
		

	}

}
