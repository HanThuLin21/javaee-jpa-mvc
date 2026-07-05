package com.turing.demo.controller.api.dto;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ApiErrorResponse extends  ApiResponse{

	private List<String> errors;
	
	public ApiErrorResponse(HttpStatus status,String errorCode,String message,List<String>errors) {
		super(status,errorCode,message);
		this.errors = errors;
	}
	
	public ApiErrorResponse(HttpStatus status,String errorCode,String message,String error) {
		super(status,errorCode,message);
		errors  = Arrays.asList(error);
	}

	public List<String> getErrors() {
		return errors;
	}

	public void setErrors(List<String> errors) {
		this.errors = errors;
	}
	
	
}
