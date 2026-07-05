package com.turing.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Book extends BaseEntity{

	private static final long serialVersionUID = 1L;

	@Column
	String title;
	
	@Column
	String author;
	
	@Column
	Integer year;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public Book() {
		super();
	}
	
	
}
