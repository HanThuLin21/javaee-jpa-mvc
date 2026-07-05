package com.turing.demo.controller.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import com.turing.demo.controller.api.common.ApiUtil;
import com.turing.demo.controller.api.dto.ApiSuccessResponse;
import com.turing.demo.controller.api.dto.SuccessCode;
import com.turing.demo.model.dto.TodoDto;

@RestController
@RequestMapping("api/demo")
public class RestDemoApi {

	RestClient restClient = RestClient.create();
	
	@Autowired
	ApiUtil apiUtil;
	
	String uriBase = "https://jsonplaceholder.typicode.com/todos";
	
	@GetMapping("/todos/{id}")
	ResponseEntity<ApiSuccessResponse<TodoDto>> getTodoById(@PathVariable Long id){
		System.out.println("getTodo "+ id);
		
		TodoDto response = restClient.get()
									.uri(uriBase+"/" + id)
									.retrieve()
									.body(TodoDto.class);
		
		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(),"Todo List Ok", response);
	}
	
	@GetMapping("/todos")
	ResponseEntity<ApiSuccessResponse<List<TodoDto>>> getTodo(){
		System.out.println("getTodo list");
		
		List<TodoDto> response = (List<TodoDto>) restClient.get()
									.uri(uriBase)
									.retrieve()
									.body(TodoDto.class);
		
		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(),"Todo List Ok", response);
	}
}
