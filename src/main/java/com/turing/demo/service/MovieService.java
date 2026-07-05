package com.turing.demo.service;

import java.util.List;
import java.util.Optional;

import com.turing.demo.model.dto.ActorDto;
import com.turing.demo.model.dto.MovieDto;

public interface MovieService {

	List<MovieDto> getAllMovies();
	Optional<MovieDto> getMovieById(Long id);
	MovieDto saveMovie(MovieDto dto);
	MovieDto updateMovie(MovieDto dto);
	MovieDto deleteMovie(Long id);
	List<ActorDto> getAllActorsInMovie(Long movieId);
	MovieDto assignActorToMovie(Long movieId,Long actorId);
}
