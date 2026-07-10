package com.nit.expensetracker.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
	public class GlobalExceptionHandler {
	
	
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<Map<String,Object>>handleUserAlreadyExistsException(UserAlreadyExistsException ex){
		Map<String,Object>response=new HashMap<>();
		response.put("timeStamp", LocalDateTime.now());
		response.put("message", ex.getMessage());
		response.put("status", HttpStatus.BAD_REQUEST.value());
		return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
		
	}
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Map<String, Object>>handleResourceNotFoundException(ResourceNotFoundException ex){
		
		Map <String ,Object> response=new HashMap<>();
		response.put("timeStamp", LocalDateTime.now());
		response.put("message", ex.getMessage());
		response.put("status", HttpStatus.NOT_FOUND.value());
		return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
		
	}
	 
	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<Map<String,Object>>handleBadCredentialsException(BadCredentialsException ex){
		Map<String,Object>response=new HashMap<>();
		response.put("timeStamp", LocalDateTime.now());
		response.put("message", ex.getMessage());
		response.put("status", HttpStatus.UNAUTHORIZED.value());
		return new ResponseEntity<>(response,HttpStatus.UNAUTHORIZED);
	}
	
	@ExceptionHandler(Exception.class)
	
	public ResponseEntity<Map<String,Object>>handleGenericException(Exception ex){
		
		Map<String,Object>response=new HashMap<>();
		response.put("timeStamp", LocalDateTime.now());
		response.put("message", ex.getMessage());
		response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
		return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
	}
		

	    

}
