package com.turing.demo.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turing.demo.bean.Mapper;
import com.turing.demo.controller.api.exception.InvalidBusinessLogicException;
import com.turing.demo.controller.api.exception.ResourceNotFoundException;
import com.turing.demo.model.Movie;
import com.turing.demo.model.MovieDetail;
import com.turing.demo.model.dto.ActorDto;
import com.turing.demo.model.dto.MovieDto;
import com.turing.demo.repository.ActorDao;
import com.turing.demo.repository.MovieDao;
import com.turing.demo.service.MovieService;

@Service
public class MovieServiceImpl implements MovieService{

	@Autowired
	Mapper mapper;
	
	@Autowired
	MovieDao movieDao;
	
	@Autowired
	ActorDao actorDao;
	
	@Override
	public List<MovieDto> getAllMovies() {
		List<Movie> movies = this.movieDao.findAll();
		return this.mapper.mapList(movies,MovieDto.class);
	}

	@Override
	public Optional<MovieDto> getMovieById(Long id) {
		Optional<Movie> movie = this.movieDao.findById(id);
		return movie.map(m -> this.mapper.map(movie, MovieDto.class));
	}

	@Override
	public MovieDto saveMovie(MovieDto dto) {
		Movie movie = new Movie();
		movie.setTitle(dto.getTitle());
		movie.setYear(dto.getYear());
		movie.setGenre(dto.getGenre());
		
		MovieDetail detail = new MovieDetail();
		detail.setDetails(dto.getDetails().getDetails());
		detail.setMovie(movie);
		movie.setMovieDetail(detail);
		
		Movie savedMovie = this.movieDao.save(movie); 
		return this.mapper.map(savedMovie, MovieDto.class);
	}

	@Override
	public MovieDto updateMovie(MovieDto dto) {
		return this.movieDao.findById(dto.getId()).map(movie -> {
			movie.setTitle(dto.getTitle());
			movie.setYear(dto.getYear());
			movie.setGenre(dto.getGenre());
			movie.getMovieDetail().setDetails(dto.getDetails().getDetails());
			return movie;
		})
		.map(movie -> {
			return this.movieDao.save(movie);
		})
		.map(movie -> this.mapper.map(movie, MovieDto.class))
		.orElseThrow(() -> new ResourceNotFoundException("Movie "+dto.getId()+" not found"));
	}

	@Override
	public MovieDto deleteMovie(Long id) {		
		return this.movieDao.findById(id)
				.map(movie -> {
					this.movieDao.findById(id);
					return movie;
				})
				.map(movie -> this.mapper.map(movie, MovieDto.class))
				.orElseThrow(() -> new ResourceNotFoundException("Movie "+ id + " not found"));
	}

	@Override
	public List<ActorDto> getAllActorsInMovie(Long movieId) {
		return this.movieDao.findById(movieId)
				.map(movie -> {
					System.out.println("Actors "+ movie.getActors().size());
					return this.mapper.mapSet(movie.getActors(), ActorDto.class);
				})
				.orElseThrow(() -> new ResourceNotFoundException("Movie "+ movieId+ " not found"));
	}

	@Override
	public MovieDto assignActorToMovie(Long movieId, Long actorId) {
		return this.movieDao.findById(movieId)
				.map(movie -> {
					return this.actorDao.findById(actorId).map(actor -> {
						Long count = this.movieDao.getMovieCountWithActor(movieId, actorId);
						if(count > 0) {
							throw new InvalidBusinessLogicException("Actor already exits in movie");
						}
						movie.getActors().add(actor);
						return this.movieDao.save(movie);
					}).map(m -> this.mapper.map(m, MovieDto.class)).orElseThrow(() -> new ResourceNotFoundException("Actor id: "+actorId+" not found"));
				}).orElseThrow(() -> new ResourceNotFoundException("Movie id: "+movieId+" not found"));
	}

}
