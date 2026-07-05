package com.turing.demo.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MovieDto {
	
	Long id;
	
	@NotBlank(message = "{required.movie.title}")
	@Size(min = 3,max = 100, message = "{size.movie.title}")
	String title;
	
	@NotNull(message = "{required.movie.year}")
	Integer year;
	
	@NotNull(message = "{required.movie.genre}")
	String genre;
	
	@NotNull(message = "{required.movie.movieDetail}")
	MovieDetailDto movieDetail;
	
//	List<CommentDto> comments = new ArrayList<>();

	public Integer getYear() {
		return year;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public MovieDetailDto getMovieDetail() {
		return movieDetail;
	}

	public void setMovieDetail(MovieDetailDto movieDetail) {
		this.movieDetail = movieDetail;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public MovieDetailDto getDetails() {
		return movieDetail;
	}

	public void setDetails(MovieDetailDto details) {
		this.movieDetail = details;
	}
	
}
