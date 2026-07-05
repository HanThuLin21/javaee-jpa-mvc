package com.turing.demo.service.impl;

import org.springframework.stereotype.Service;

import com.turing.demo.service.GreetingService;

@Service
public class GreetingServiceImpl implements GreetingService{

	@Override
	public String greet() {
		return "Hello from Service";
	}

}
