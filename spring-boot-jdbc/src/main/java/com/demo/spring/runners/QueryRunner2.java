package com.demo.spring.runners;

import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.demo.spring.dao.EmpDao;
import com.demo.spring.entities.Emp;

//@Component
public class QueryRunner2 implements CommandLineRunner {

	private EmpDao empDao;
	
	public QueryRunner2(EmpDao empDao) {
		this.empDao = empDao;
	}

	@Override
	public void run(String... args) throws Exception {
	
		/*
		 * Optional<Emp> empOp=empDao.findById(1005); if(empOp.isPresent()) { Emp e=
		 * empOp.get(); }else { System.out.println("Emp Not found"); }
		 */
		
		//empDao.findAll().forEach(System.out::println);
		Emp emp= new Emp(114, "Santosh", "Bangalore", 56000.0);
		
		empDao.save(emp);
		//empDao.update(emp);
		
		System.out.println("Emp saved..");

	}

}
