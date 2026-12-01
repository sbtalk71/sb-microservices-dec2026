package com.demo.spring.dao;

import java.util.List;
import java.util.Optional;

import com.demo.spring.entities.Emp;

public interface EmpDao {
	public Optional<Emp> findById(Integer id);

	public List<Emp> findAll();

	public void save(Emp e);

	public void update(Emp e);

	public void delete(Integer id);
}
