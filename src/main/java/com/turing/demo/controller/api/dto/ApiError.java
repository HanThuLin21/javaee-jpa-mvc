package com.turing.demo.controller.api.dto;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ApiError {

	HttpStatus status;
	String code;
	String message;
	List<String> errors;
	
	public ApiError(HttpStatus status, String code, String message, List<String> errors) {
		super();
		this.status = status;
		this.code = code;
		this.message = message;
		this.errors = errors;
	}
	
	public ApiError(HttpStatus status, String code, String message, String error) {
		super();
		this.status = status;
		this.code = code;
		this.message = message;
		errors = Arrays.asList(error);
	}
}
