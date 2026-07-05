package com.turing.demo.model;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;

@Entity
public class Director extends Human{
	
	private Address address;
	
	@JsonIgnore
	@ManyToMany(fetch = FetchType.LAZY,
				cascade = {CascadeType.MERGE,CascadeType.PERSIST},
				mappedBy = "directors")
	private Set<Movie> movie = new HashSet<>();

	@Override
	public String toString() {
		return "Director" + super.toString() + "]";
	}

	public Set<Movie> getMovie() {
		return movie;
	}

	public void setMovie(Set<Movie> movie) {
		this.movie = movie;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	
	
	
}
