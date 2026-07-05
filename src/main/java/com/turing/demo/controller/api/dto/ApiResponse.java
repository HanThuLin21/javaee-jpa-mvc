package com.turing.demo.controller.api.dto;

import java.util.Date;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ApiResponse<T> {

	HttpStatus status;
	String code;
	String message;
	private Date responseAt;
	
	public HttpStatus getStatus() {
		return status;
	}
	public void setStatus(HttpStatus status) {
		this.status = status;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Date getDate() {
		return responseAt;
	}
	public void setData(Date date) {
		this.responseAt = date;
	}
	
	public ApiResponse(HttpStatus status, String code, String message) {
		super();
		this.status = status;
		this.code = code;
		this.message = message;
		this.responseAt = new Date();
	}

	
}
