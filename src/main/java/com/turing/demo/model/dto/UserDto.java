package com.turing.demo.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserDto {

	@NotBlank(message = "required.user.username")
	private String username;
	
	@NotBlank(message = "required.user.password")
	private String password;


	public UserDto() {
		super();
	}

	public UserDto(@NotBlank(message = "required.user.username") String username,
			@NotBlank(message = "required.user.password") String password) {
		super();
		this.username = username;
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
}
