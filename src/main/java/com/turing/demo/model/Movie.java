package com.turing.demo.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Movie extends BaseEntity{

	@Column
	String title;
	@Column
	Integer year;
	
	@Column
	String genre;
	
	@OneToOne(mappedBy = "movie",cascade = CascadeType.ALL,orphanRemoval = true)
	MovieDetail movieDetail;
	
	@OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
	@JoinColumn(name = "movie_id")
	List<Comment> comments = new ArrayList<>();
	
	@ManyToMany(fetch = FetchType.LAZY,
				cascade = {CascadeType.MERGE,CascadeType.PERSIST})
	@JoinTable(name = "actor_in_movie",
			   joinColumns = {@JoinColumn(name = "movie_id")},
			   inverseJoinColumns =  {@JoinColumn(name = "actor_id")})
	 Set<Actor> actors = new HashSet<>();
	
	
	@ManyToMany(fetch = FetchType.LAZY,
				cascade = {CascadeType.MERGE,CascadeType.PERSIST})
	@JoinTable(name = "director_in_movie",
				joinColumns = {@JoinColumn(name = "movie_id")},
				inverseJoinColumns = {@JoinColumn(name = "director_id")})
	Set<Director> directors = new HashSet<>();

	public Set<Director> getDirectors() {
		return directors;
	}

	public void setDirectors(Set<Director> directors) {
		this.directors = directors;
	}

	public String getTitle() {
		return title;
	}

	public Set<Actor> getActors() {
		return actors;
	}

	public void setActors(Set<Actor> actors) {
		this.actors = actors;
	}

	public List<Comment> getComments() {
		return comments;
	}

	public void setComments(List<Comment> comments) {
		this.comments = comments;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public MovieDetail getMovieDetail() {
		return movieDetail;
	}

	public void setMovieDetail(MovieDetail movieDetail) {
		this.movieDetail = movieDetail;
	}

	@Override
	public String toString() {
		return "Movie [title=" + title + ", year=" + year + ", genre=" + genre + ", movieDetail=" + movieDetail
				+ ", comments=" + comments + ", actors=" + actors + ", directors=" + directors + "]";
	}
	
}
