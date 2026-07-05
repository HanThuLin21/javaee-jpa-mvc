package com.turing.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turing.demo.service.GreetingService;

@RestController
@RequestMapping(value = "api")
public class HelloController {
	
	@Autowired
	GreetingService greetSerice;

	@GetMapping(value = "/hello")
	public String hello() {
		System.out.println("Hello Controller after Aspect /hello");
		return this.greetSerice.greet();
	}
	
	@GetMapping(value = "/hi")
	public String hi() {
		System.out.println("Hello Controller after Aspect /hi");
		return "hi";
	}
}
