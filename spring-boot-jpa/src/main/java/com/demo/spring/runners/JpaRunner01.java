package com.demo.spring.runners;

import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.demo.spring.dao.EmpDao;
import com.demo.spring.entities.Emp;
//@Component
public class JpaRunner01 implements CommandLineRunner {

	private EmpDao empDao;
	
	public JpaRunner01(EmpDao empDao) {
		this.empDao = empDao;
	}

	@Override
	public void run(String... args) throws Exception {
		//findeOne();

		System.out.println("The DAO Impl: "+empDao.getClass().getName());
		//save();
		//empDao.delete(116);
		empDao.findAll().forEach(System.out::println);
	}

	private void findeOne() {
		Optional<Emp> empOp=empDao.findById(1040);
		if(empOp.isPresent()) {
			System.out.println(empOp.get());
		}else {
			System.out.println("Emp not found..");
		}
	}
	
	private void save() {
		Emp emp = new Emp(116,"Ranjan","Hyderabad",67000.0);
		empDao.save(emp);
	}

}
