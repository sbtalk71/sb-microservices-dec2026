package com.demo.spring.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClient.Builder;

import com.demo.spring.entities.Emp;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class HrService {

	private RestClient.Builder clientBuilder;

	public HrService(Builder clientBuilder) {
		this.clientBuilder = clientBuilder;
	}
	
	@Value("${hr.base.url}")
	private String baseUrl;
	
	@CircuitBreaker(name="hr-service-cb", fallbackMethod = "getEmpDetailsFallback")
	public Emp getEmpDetails(Integer id) {
		
		ResponseEntity<Emp> responseEntity=this.clientBuilder.build()
				.get().uri(baseUrl+"/"+id)
				.accept(MediaType.APPLICATION_JSON)
				.retrieve()
				.toEntity(Emp.class);
		
		return responseEntity.getBody();
	}
	
	public Emp getEmpDetailsFallback(Throwable t) {
		
		return new Emp(0, "Service down", "Service down", 0.0);
	}
}
