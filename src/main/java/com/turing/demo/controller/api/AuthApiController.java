package com.turing.demo.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.turing.demo.model.dto.UserDto;
import com.turing.demo.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthApiController {
	
	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void userRegister(@RequestBody UserDto registerRequest) throws Exception {
		authService.register(registerRequest);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> userLogin(@RequestBody UserDto loginRequest){
		return ResponseEntity.ok(authService.login(loginRequest));
	}
}
