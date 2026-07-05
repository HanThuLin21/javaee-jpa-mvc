package com.turing.demo.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.turing.demo.model.Role;
import com.turing.demo.model.User;
import com.turing.demo.model.dto.UserDto;
import com.turing.demo.repository.UserDao;
import com.turing.demo.security.JwtService;
import com.turing.demo.security.SecurityUtil;
import com.turing.demo.service.AuthService;

import jakarta.transaction.Transactional;

@Service
public class AuthServiceImpl implements AuthService{
	
	@Autowired
	private SecurityUtil securityUtil;
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private UserDao userDao;

	@Transactional
	@Override
	public void register(UserDto userDto) throws Exception {
		User existingUser = this.userDao.findByUsername(userDto.getUsername());
		
		if(existingUser != null) {
			throw new Exception("User already existed");
		}else {
			User user = new User();
			user.setUsername(userDto.getUsername());
			user.setPassword(this.securityUtil.getHash(userDto.getPassword()));
			
			Role role1 = new Role();
			role1.setRole("ROLE_USER");
			user.getRoles().add(role1);
			
			this.userDao.save(user);
			
			userDto.setPassword(user.getPassword());
		}
	}

	@Override
	public String login(UserDto userDto) {
		System.out.println("Login attempt " + userDto.getUsername());
		authManager.authenticate(new UsernamePasswordAuthenticationToken(userDto.getUsername(),userDto.getPassword()));
		System.out.println("Login ok "+ userDto.getUsername());
		User user = userDao.findByUsername(userDto.getUsername());
		return this.jwtService.generateToken(user);
	}

}
