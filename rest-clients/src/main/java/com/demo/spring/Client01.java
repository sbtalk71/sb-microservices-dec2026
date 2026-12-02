package com.demo.spring;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import com.demo.spring.entities.Emp;

public class Client01 {

	public static void main(String[] args) {
		
		/*
		 * RestTemplate restTemplate=new RestTemplate();
		 * 
		 * String response=restTemplate.getForObject("http://localhost:8081/emp/104",
		 * String.class); System.out.println(response);
		 * 
		 * ResponseEntity<String>
		 * responseEntity=restTemplate.getForEntity("http://localhost:8081/emp/104",
		 * String.class);
		 * 
		 * System.out.println(responseEntity.getBody());
		 */
		
		RestClient restClient=RestClient.create();
		
		ResponseEntity<String> responseEntity1=restClient.get().uri("http://localhost:8081/emp/104")
						.accept(MediaType.APPLICATION_JSON)
						.retrieve()
						.toEntity(String.class);
	
		System.out.println(responseEntity1.getBody());

		
		ResponseEntity<Emp> responseEntity2=restClient.get().uri("http://localhost:8081/emp/104")
				.accept(MediaType.APPLICATION_JSON)
				.retrieve()
				.toEntity(Emp.class);

System.out.println(responseEntity2.getBody());
	}

}
