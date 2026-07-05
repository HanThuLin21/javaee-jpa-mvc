package com.turing.demo.model.dto;

import lombok.Data;

@Data
public class MovieDetailDto {

	Long id;
	
	String details;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}
	
}
