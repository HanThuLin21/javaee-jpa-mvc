package com.turing.demo.repository.qbe;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.ExampleMatcher.StringMatcher;

import com.turing.demo.model.Movie;
import com.turing.demo.repository.MovieDao;

import jakarta.transaction.Transactional;

@SpringBootTest
public class MovieQbeTest {

	@Autowired
	MovieDao movieDao;
	
//	@Test
	@Transactional
	public void testQbe() {
		Movie m = new Movie();
		m.setTitle("John Wick");
		
		List<Movie> movies = this.movieDao.findAll(Example.of(m));
		movies.forEach(System.err::println);
	}
	
	@Test
	@Transactional
	public void testWithMatcher() {
		Movie movie = new Movie();
		movie.setTitle("The");
		movie.setYear(2015);
		ExampleMatcher matcher = ExampleMatcher.matching().
							withStringMatcher(StringMatcher.CONTAINING).
							withIgnorePaths("year");
		
		List<Movie> movies = this.movieDao.findAll(Example.of(movie, matcher));
		movies.forEach(System.err::println);
	}
}
