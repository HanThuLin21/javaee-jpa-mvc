package com.turing.demo.service;

import com.turing.demo.model.dto.UserDto;

public interface AuthService {

	public void register(UserDto userDto) throws Exception;
	
	public String login(UserDto userDto);
}
