package com.turing.demo.model;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;

@Entity
public class Actor extends Human{

	@JsonIgnore
	@ManyToMany(fetch = FetchType.LAZY,
				cascade = {CascadeType.MERGE,CascadeType.PERSIST},
				mappedBy = "actors")
	private Set<Movie> movies = new HashSet<>();

	public Set<Movie> getMovies() {
		return movies;
	}

	public void setMovies(Set<Movie> movies) {
		this.movies = movies;
	}

	
}
