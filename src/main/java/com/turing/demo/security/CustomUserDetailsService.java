package com.turing.demo.security;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.turing.demo.model.User;
import com.turing.demo.repository.UserDao;

import jakarta.transaction.Transactional;

@Service
public class CustomUserDetailsService implements UserDetailsService{

	@Autowired
	UserDao userDao;
	
	@Transactional
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userDao.findByUsername(username);
		System.out.println("loadByUserName "+ user.getUsername());
		if(user == null) {
			throw new UsernameNotFoundException(username);
		}
		return createSpringSecurityUser(user);
	}

	@Transactional
	private UserDetails createSpringSecurityUser(User user) {
	    List<GrantedAuthority> grantedAuthorities = user.getRoles().stream()
	            .map(role -> new SimpleGrantedAuthority(role.getRole()))
	            .collect(Collectors.toList());

	    return new org.springframework.security.core.userdetails.User(
	            user.getUsername(),
	            user.getPassword(),
	            grantedAuthorities
	    );
	}
}
