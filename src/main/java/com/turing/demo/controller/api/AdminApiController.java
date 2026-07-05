package com.turing.demo.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turing.demo.controller.api.common.ApiUtil;
import com.turing.demo.controller.api.dto.ApiSuccessResponse;
import com.turing.demo.controller.api.dto.SuccessCode;

@RestController
@RequestMapping("/api/admin")
public class AdminApiController {

	@Autowired
	ApiUtil apiUtil;
	
	@GetMapping
	public ResponseEntity<ApiSuccessResponse<String>> getAdminData(){
		System.out.println("Admin API");
		
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String currentPrincipalName = authentication.getName();
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		
		System.out.println(authentication.getPrincipal());
		System.out.println(authentication.getPrincipal().getClass());
		System.out.println("Loggined username "+ currentPrincipalName);
		System.out.println("User has authorities " + userDetails.getAuthorities());
		
		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get all movies", "Admin Data");
	}
}
