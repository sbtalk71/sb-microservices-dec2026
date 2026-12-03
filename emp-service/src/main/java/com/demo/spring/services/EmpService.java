package com.demo.spring.services;

import java.util.List;
import java.util.Optional;

import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.demo.spring.entities.Emp;
import com.demo.spring.exceptions.EmpExistsException;
import com.demo.spring.exceptions.EmpNotFoundException;
import com.demo.spring.repositories.EmpRepository;

import io.micrometer.observation.annotation.Observed;

@Service
public class EmpService {

	private EmpRepository empRepository;

	public EmpService(EmpRepository empRepository) {
		this.empRepository = empRepository;
	}
	
	@Cacheable(value = "employees",key = "#id")
	@Observed(name="find.emp.one")
	public Emp findByEmpId(Integer id) {
		
		Optional<Emp> empOp=empRepository.findById(id);
		
		if(empOp.isPresent()) {
			return empOp.get();
		}else {
			throw new EmpNotFoundException("Emp not found");
		}
	}
	
	@Cacheable(value = "employeeList")
	@Observed(name="find.emp.all")
	public List<Emp> getEmpList(){
		return empRepository.findAll();
	}
	
	@CachePut(value="employees",key="#e.empNo")
	public Emp save(Emp e) {
		
		if(empRepository.existsById(e.getEmpNo())) {
			throw new EmpExistsException("Employee Exists");
		}else {
			return empRepository.save(e);
		}
	}
	
	public Emp updateEmp(Emp e) {
		if(empRepository.existsById(e.getEmpNo())){
			return empRepository.save(e);
		}else {
			throw new EmpNotFoundException("Emp not found with id "+e.getEmpNo());
		}
	}
	
	public void deleteEmp(Integer id) {
		if(empRepository.existsById(id)){
			empRepository.deleteById(id);
		}else {
			throw new EmpNotFoundException("Emp not found with id "+id);
		}
	}
}
