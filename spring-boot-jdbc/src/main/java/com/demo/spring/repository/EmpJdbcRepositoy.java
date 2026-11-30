package com.demo.spring.repository;

import org.springframework.data.repository.CrudRepository;

import com.demo.spring.entities.Emp;

public interface EmpJdbcRepositoy extends CrudRepository<Emp, Integer> {

	
}
