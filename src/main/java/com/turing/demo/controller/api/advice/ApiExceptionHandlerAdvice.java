package com.turing.demo.controller.api.advice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.turing.demo.controller.api.dto.ApiErrorResponse;
import com.turing.demo.controller.api.dto.ErrorCode;
import com.turing.demo.controller.api.exception.BeanValidationException;
import com.turing.demo.controller.api.exception.InvalidBusinessLogicException;
import com.turing.demo.controller.api.exception.ResourceNotFoundException;

@ControllerAdvice
public class ApiExceptionHandlerAdvice {
	
	@ResponseStatus(code = HttpStatus.NOT_FOUND)
	@ExceptionHandler(exception = ResourceNotFoundException.class)
	public ResponseEntity<Object>handleNotFoundException(ResourceNotFoundException ne){
		
		System.err.println("Not found exception handled "+ ne.getMessage());
		String error = ne.getMessage();
		
		ApiErrorResponse apiError = new ApiErrorResponse
		(HttpStatus.NOT_FOUND, ErrorCode.INVALID_MOVIE_ID.toString(), ne.getLocalizedMessage(), error);
		
		return new ResponseEntity<Object>(apiError,new HttpHeaders(),apiError.getStatus());
	}
	
	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	@ExceptionHandler(exception = BeanValidationException.class)
	public ResponseEntity<Object>handleBeanValidationException(BeanValidationException be){
		
		System.err.println("Not found exception handled "+ be.getMessage());
		System.err.println("BeanValidationException");
		
		List<String> errorMessage = new ArrayList<String>();
		for(ObjectError error : be.getErrors()) {
			errorMessage.add(error.getDefaultMessage());
		}
		
		ApiErrorResponse apiError = new ApiErrorResponse
		(HttpStatus.BAD_REQUEST, ErrorCode.BEAN_VALIDATION_ERROR.toString(),be.getLocalizedMessage(),errorMessage);
		
		return new ResponseEntity<Object>(apiError,new HttpHeaders(),apiError.getStatus());
	}
	
	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	@ExceptionHandler(exception = InvalidBusinessLogicException.class)
	public ResponseEntity<Object> handleBusinessLogicException(InvalidBusinessLogicException be){
		String error = be.getMessage();
		System.out.println("InvalidBusinessLogicException");
		
		ApiErrorResponse apiError = new ApiErrorResponse
		(HttpStatus.BAD_REQUEST,ErrorCode.INVALID_BUSINESSLOGIC.toString(),be.getLocalizedMessage(),error);
		
		return new ResponseEntity<Object>(apiError,new HttpHeaders(),apiError.getStatus());
	}
}
