package com.demo.spring.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.demo.spring.util.ResponseMessage;

@RestControllerAdvice
public class EmpExceptionHandler {

	@ExceptionHandler(EmpNotFoundException.class)
	public ResponseEntity<ResponseMessage> handleRuntimeException(EmpNotFoundException ex){
		return ResponseEntity.noContent().build();
	}
	
	@ExceptionHandler(EmpExistsException.class)
	public ResponseEntity<ResponseMessage> handleRuntimeException(EmpExistsException ex){
		return ResponseEntity.badRequest().body(new ResponseMessage(ex.getMessage()));
	}
}
