package com.turing.demo.repository.querymethod;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.test.annotation.Rollback;

import com.turing.demo.model.Movie;
import com.turing.demo.model.dto.TitleAndYear;
import com.turing.demo.model.dto.TitleWithYear;
import com.turing.demo.repository.MovieDao;

import jakarta.transaction.Transactional;

@Rollback(false)
@SpringBootTest
public class MovieQueryTest {

	@Autowired
	MovieDao movieDao;
	
	//@Test
	@Transactional
	public void TestQueryByTitle() {
		//List<Movie> movie = this.movieDao.findByTitle("Titanic");
//		List<Movie> movie = this.movieDao.findByGenreAndYear("Comedy", 1994);
//		List<Movie> movie = this.movieDao.findByGenreOrderByYearDesc("Drama");
//		List<Movie> movie = this.movieDao.findByTitleLike("%Top%");
		List<String> genre = new ArrayList<>();
		genre.add("Drama");
		genre.add("Action");
		
		List<Movie> movies = this.movieDao.findByGenreIn(genre);
		movies.forEach(System.err::println);
	}
	
	//@Test
	@Transactional
	public void TestPagination() {
		PageRequest page = PageRequest.of(0, 4);
		Page<Movie> movies = this.movieDao.findAll(page);
		movies.forEach(System.err::println);
	}
	
	
	//@Test
	@Transactional
	public void TestSort() {
		List<Movie> movies = this.movieDao.findAll(Sort.by("year").descending());
		movies.forEach(System.err::println);
	}
	
//	@Test
	@Transactional
	public void TestJPQL() {
//		Movie movie = this.movieDao.getMovieById(1L);
//		List<Movie> movies = this.movieDao.getMovieByYear(1994);
		List<Movie> movies = this.movieDao.getAllMovies();
		
//		System.err.println("Movie "+ movie );
		movies.forEach(System.err::println);
	}
	
	//@Test
	@Transactional
	public void TestUpdateMovieGenre() {
		int effectedRow =  this.movieDao.updateMovieGenreById(2L, "Thriller");
		System.err.println("Row effected "+ effectedRow);
	}

	//@Test
	@Transactional
	public void TestJoinMoive() {
		List<Movie> movies = this.movieDao.getMoviesWithActors();
		movies.forEach(System.err::println);
	}
	
//	@Test
	@Transactional
	public void TestProjection() {
//		List<TitleAndYear> titles = this.movieDao.getAllMovieTitle();
//		List<TitleAndYear> titles = this.movieDao.getTitles();
//		List<TitleWithYear> titles = this.movieDao.getTitleWithRecord();
//		List<String> details = this.movieDao.getAllMovieDetails();
		
//		List<Movie> movies = this.movieDao.getMoviesByTitle("The");
		List<Movie> movies = this.movieDao.getMoviesWithActorLazy("Leo");
		for(Movie movie: movies) {
			System.err.println(movie);
		}
	}
	
	@Test
	@Transactional
	public void TestMovieTotal() {
//		Long total =  this.movieDao.getTotalMovie();
//		List<String> genre = this.movieDao.getAllGenreWithMovieCount(3);
//		List<Movie> year = this.movieDao.getAllMovieOrderByYear();
//		List<Movie> movies = this.movieDao.getAllMovieLimit(4);
		List<Movie> movies = this.movieDao.getAllMovieWithNative();
		movies.forEach(System.err::println);
	}
	
}


