package com.sathya.employee.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.employee.model.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex){
		
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
        
		apiErrorResponse.setMessage("Employee not found");
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.header("error info", "The Employee Not Found")
				.body(apiErrorResponse);
		
	}

	@ExceptionHandler(IllegelDepArgumentException.class)
	public ResponseEntity<APIErrorResponse> handleBadRequest (IllegelDepArgumentException ib){
		
     APIErrorResponse apiErrorResponse = new APIErrorResponse();
        
		apiErrorResponse.setMessage("Employee not found");
		apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.header("error info", "The Employee Not Found")
				.body(apiErrorResponse);
		
	}
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleBadRequest (MethodArgumentNotValidException ex){
		
    Map<String,String> errors = new HashMap<>();
    ex.getBindingResult()
    .getAllErrors()
    .forEach(error -> {
    	String fieldName = ((FieldError) error).getField();
    	String message = error.getDefaultMessage();
    	errors.put(fieldName, message);
    }); 
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.header("error info", "The Employee Not Found")
				.body(errors);
}
}
