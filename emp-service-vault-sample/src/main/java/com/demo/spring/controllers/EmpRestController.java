package com.demo.spring.controllers;

import com.demo.spring.repositories.EmpRepository;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.demo.spring.entities.Emp;
import com.demo.spring.services.EmpService;
import com.demo.spring.util.ResponseMessage;

@RestController
@RequestMapping("/emp")
public class EmpRestController {
private final EmpRepository empRepository;
private EmpService empService;

public EmpRestController(EmpService empService, EmpRepository empRepository) {
	this.empService = empService;
	this.empRepository = empRepository;
}

@GetMapping(path="/{empId}", produces = MediaType.APPLICATION_JSON_VALUE)
public ResponseEntity<Emp> getEmpById(@PathVariable("empId") Integer id){
	return ResponseEntity.ok(empService.findByEmpId(id));
}

@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public ResponseEntity<List<Emp>> getAllEmps(){
	return ResponseEntity.ok(empService.getEmpList());
}

@PostMapping(path="/save",consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
public ResponseEntity<Emp> stroreToDb(@RequestBody Emp emp){
	return ResponseEntity.ok(empService.save(emp));
}

@PutMapping(path="/update",consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
public ResponseEntity<Emp> update(@RequestBody Emp emp){
	return ResponseEntity.ok(empService.updateEmp(emp));
}

@DeleteMapping(path="/delete/{id}")
public ResponseEntity<ResponseMessage> delete(@PathVariable Integer id){
	empService.deleteEmp(id);
	return ResponseEntity.ok(new ResponseMessage("Employee Removed"));
}


/*
 * @ExceptionHandler(RuntimeException.class) public ResponseEntity<String>
 * handleRuntimeException(RuntimeException ex){ return
 * ResponseEntity.badRequest().body(ex.getMessage()); }
 */
	
}
