package com.turing.demo.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.demo.model.dto.UserDto;

@SpringBootTest
public class AuthTest {
	
	@Autowired
	AuthService authService;
	
	@Test
	public void TestAuth() {
		UserDto userDto = new UserDto();
		userDto.setUsername("user");
		userDto.setPassword("user");
		
		try{
			this.authService.register(userDto);
		}catch(Exception e) {
			System.err.println("User Registration Failed");
		}
	}

}
