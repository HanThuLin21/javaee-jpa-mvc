package com.turing.demo.controller.api.exception;

public class InvalidBusinessLogicException extends RuntimeException{

	public InvalidBusinessLogicException(String message) {
		super(message);
	}
}
