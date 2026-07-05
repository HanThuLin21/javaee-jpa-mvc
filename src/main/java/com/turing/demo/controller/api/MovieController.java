package com.turing.demo.controller.api;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turing.demo.controller.api.common.ApiUtil;
import com.turing.demo.controller.api.dto.ApiSuccessResponse;
import com.turing.demo.controller.api.dto.SuccessCode;
import com.turing.demo.controller.api.exception.BeanValidationException;
import com.turing.demo.controller.api.exception.ResourceNotFoundException;
import com.turing.demo.model.dto.ActorDto;
import com.turing.demo.model.dto.MovieDto;
import com.turing.demo.service.MovieService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/movies")
public class MovieController {

	@Autowired
	MovieService movieService;
	
	@Autowired
	ApiUtil apiUtil;
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	ResponseEntity<ApiSuccessResponse<List<MovieDto>>> getAllMovies(){
		List<MovieDto> movies = this.movieService.getAllMovies();
		System.out.println("Movie Length "+ movies.size());
		return this.apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Movie list ok", movies);
	}
	
	@GetMapping(value = "/{id}")
	ResponseEntity<ApiSuccessResponse<MovieDto>> getMovieById(@PathVariable Long id){
		Optional<MovieDto> movie = this.movieService.getMovieById(id);
		return movie.map(m -> this.apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(),"Movie "+id+" returned",m))
				.orElseThrow(() -> new ResourceNotFoundException("Movie "+id+ " not found"));
	}
	
	@PostMapping
	ResponseEntity<ApiSuccessResponse<MovieDto>> saveMovie(@Valid @RequestBody MovieDto movieDto, BindingResult result) throws BeanValidationException{
		if(result.hasErrors()) {
			throw new BeanValidationException(result.getAllErrors());
		}else {
			MovieDto savedMovie = this.movieService.saveMovie(movieDto);
			return this.apiUtil.buildSuccessResponse(HttpStatus.CREATED, SuccessCode.SUCCESS.toString(),"Saved Movie : "+savedMovie, savedMovie);
		}
	}
	
	@PutMapping(value = "/{id}")
	ResponseEntity<ApiSuccessResponse<MovieDto>> updateMovie(@PathVariable Long id, @Valid @RequestBody MovieDto movieDto, BindingResult result) throws BeanValidationException{
		movieDto.setId(id);
		System.out.println("Updated Movie "+ movieDto);
		
		if(result.hasErrors()) {
			throw new BeanValidationException(result.getAllErrors());
		}else {
			MovieDto updatedMovie = this.movieService.updateMovie(movieDto);
			return this.apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Movie "+updatedMovie+" updated", updatedMovie);
		}
	}
	
	@DeleteMapping(value = "/{id}")
	ResponseEntity<ApiSuccessResponse<MovieDto>> deleteMovie(@PathVariable Long id){
		MovieDto deletedMovie = this.movieService.deleteMovie(id);
		return this.apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(),"Movie "+deletedMovie+" deleted" ,deletedMovie);
	}
	
	@GetMapping(value = "/{movieId}/actors")
	ResponseEntity<ApiSuccessResponse<List<ActorDto>>> actorsInMovie(@PathVariable Long movieId){
		List<ActorDto> actors = this.movieService.getAllActorsInMovie(movieId);
		return this.apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(),"Actors List Success", actors);
	}
	
	@PostMapping(value = "/{movieId}/assign/actors/{actorId}")
	ResponseEntity<ApiSuccessResponse<MovieDto>>assignActorInMovie(@PathVariable Long movieId,@PathVariable Long actorId){
		MovieDto movie = this.movieService.assignActorToMovie(movieId, actorId);
		return this.apiUtil.buildSuccessResponse(HttpStatus.OK,SuccessCode.SUCCESS.toString(),"Actors assigned to movie",movie);
	}
	
}
