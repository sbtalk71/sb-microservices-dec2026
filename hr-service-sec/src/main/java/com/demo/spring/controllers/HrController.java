package com.demo.spring.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.spring.entities.Emp;
import com.demo.spring.services.HrService;

@RestController
@RequestMapping("/hr")
public class HrController {
	
	private HrService hrService;
	
	public HrController(HrService hrService) {
		this.hrService = hrService;
	}


	@GetMapping(path="/get/{id}")
	public ResponseEntity<Emp> getEmpData(@PathVariable Integer id){
		
		return ResponseEntity.ok(hrService.getEmpDetails(id));
	}
}
