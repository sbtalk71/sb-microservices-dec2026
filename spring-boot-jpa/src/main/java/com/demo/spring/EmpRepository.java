package com.demo.spring;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.demo.spring.entities.Emp;

public interface EmpRepository extends JpaRepository<Emp, Integer> {

	@Query("select e from Emp e where city=:city")
	List<Emp> findAllByCity(String city);
	
}
