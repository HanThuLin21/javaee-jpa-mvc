package com.turing.demo.repository;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.demo.model.Actor;
import com.turing.demo.model.Comment;
import com.turing.demo.model.Director;
import com.turing.demo.model.Movie;
import com.turing.demo.model.MovieDetail;

import jakarta.transaction.Transactional;

@Rollback(false)
@SpringBootTest
public class MovieDaoTest {
	
	@Autowired
	private MovieDao movieDao;
	
	@Autowired
	private MovieDetailDao detailDao;
	
	@Autowired
	private ActorDao actorDao;
	
	@Autowired
	private DirectorDao directorDao;
	
	//@Transactional
	//@Test
	public void TestFindAll() {
		List<Movie> movies = this.movieDao.findAll();
		movies.forEach(movie -> System.out.println(movie));
	}
	
	//@Transactional
	//@Test
	public void TestFindById() {
		Optional<Movie> result = this.movieDao.findById(1L);
		Movie movie	= result.get();
		System.out.println("Movie " + movie);
	}
	
	@Transactional
//	@Test
	public void TestSave() {
		Movie movie = new Movie();
		movie.setTitle("Die Hard");
		movie.setYear(1988);
		movie.setGenre("Action");
		
		MovieDetail details = new MovieDetail();
		details.setDetails("The story takes place on Christmas Eve in Los Angeles. John McClane, a street-smart New York City police officer, arrives at the Nakatomi Plaza to reconcile with his estranged wife, Holly, during her company's holiday party.");
		details.setMovie(movie);
		movie.setMovieDetail(details);
		
		this.movieDao.save(movie);
	}
	
	//@Transactional
	//@Test
	public void TestUpdateMovie() {
		Optional<Movie> result = this.movieDao.findById(4L);
		Movie movie = result.get();
		movie.setTitle("Top Gun: Maverick");
		movie.setYear(2022);
		movie.setGenre("Action");
		
		Optional<MovieDetail> findDetail = this.detailDao.findById(4L);
		MovieDetail detail = findDetail.get();
		detail.setDetails("a high-octane action drama following LT Pete \"Maverick\" Mitchell (Tom Cruise), a reckless Navy fighter pilot at the elite Fighter Weapons School");
		movie.setMovieDetail(detail);
		this.movieDao.save(movie);
	}
	
	//@Transactional
	//@Test
	public void TestOneToManyComment() {
		Optional<Movie> result = this.movieDao.findById(1L);
		Movie movie = result.get();
		
		Comment c1 = new Comment();
		c1.setComment("Comment 1");
		
		Comment c2 = new Comment();
		c2.setComment("Comment 2");
		
		movie.getComments().add(c1);
		movie.getComments().add(c2);
		this.movieDao.save(movie);
	}
	
	//@Transactional
	//@Test
	public void TestDeleteComment() {
		Optional<Movie> result = this.movieDao.findById(1L);
		Movie movie =  result.get();
		
		movie.getComments().remove(7);
		this.movieDao.save(movie);
	}
	
	//@Transactional
	//@Test
	public void TestSizeComment() {
		Optional<Movie> result = this.movieDao.findById(1L);
		Movie movie = result.get();
		
		 var movies = movie.getComments().size();
		 System.out.println(movies);
	}
	
	
	//@Transactional
	//@Test
	public void TestUpdateComment() {
		Optional<Movie> result = this.movieDao.findById(1L);
		Movie movie = result.get();
		
		Comment comment = movie.getComments().get(2);
		comment.setComment("Updated Comment 3");
		
		this.movieDao.save(movie);
	}
	
	@Transactional
	@Test
	public void TestManyToManyActor() {
		Optional<Movie> result = this.movieDao.findById(3L);
		Movie movie = result.get();
		
		Optional<Actor> actorResult = this.actorDao.findById(5L);
		Actor actor = actorResult.get();
		
		movie.getActors().add(actor);
		this.movieDao.save(movie);
	}
	
	@Transactional
//	@Test
	public void TestManyToManyDirector() {
		Optional<Movie> result = this.movieDao.findById(1L);
		Movie movie = result.get();
		
		Optional<Director> directorResult = this.directorDao.findById(1L);
		Director director = directorResult.get();
		
		movie.getDirectors().add(director);
		this.movieDao.save(movie);
	}
}
