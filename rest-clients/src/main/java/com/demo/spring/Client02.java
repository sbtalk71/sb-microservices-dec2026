package com.demo.spring;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import com.demo.spring.entities.Emp;

public class Client02 {

	public static void main(String[] args) {
		
		
		RestClient restClient=RestClient.create();
		
		Emp emp = new Emp(122, "Naresh", "Chennai", 70000.0);
		
	ResponseEntity<Emp> responseEntity=	restClient.post().uri("http://localhost:8081/emp/save")
		.body(emp)
		.accept(MediaType.APPLICATION_JSON)
		.contentType(MediaType.APPLICATION_JSON)
		.retrieve()
		.toEntity(Emp.class);
	
	System.out.println(responseEntity.getBody());
	}

}
