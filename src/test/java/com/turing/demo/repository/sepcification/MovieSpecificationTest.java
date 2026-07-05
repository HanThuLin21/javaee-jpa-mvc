package com.turing.demo.repository.sepcification;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.demo.model.Movie;
import com.turing.demo.repository.MovieDao;
import com.turing.demo.repository.specification.MovieSpecification;

import jakarta.transaction.Transactional;

@Rollback(false)
@SpringBootTest
public class MovieSpecificationTest {

	@Autowired
	private MovieDao movieDao;
	
//	@Test
	@Transactional
	public void testSpecification() {
//		List<Movie> movies = this.movieDao.findAll(MovieSpecification.getAllMovieInYear(1994));
//		List<Movie> movies = this.movieDao.findAll(MovieSpecification.getAllMovieWithTitleAndYear(null, 1994L));
//		List<Movie> movies = this.movieDao.findAll(MovieSpecification.getAllMovieWithActor("Tom"));
		List<Movie> movies = this.movieDao.findAll(MovieSpecification.getMovieWithActorAndDirector("Tom", "James"));
		movies.forEach(System.err::println);
	}
	
	@Test
	@Transactional
	public void testOrderBy() {
		List<Movie> movies = this.movieDao.findAll(MovieSpecification.getAllMoviesOrderByYear());
		movies.forEach(System.err::println);
	}
	
}
