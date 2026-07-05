package com.turing.demo.repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.turing.demo.model.Movie;
import com.turing.demo.model.dto.TitleAndYear;
import com.turing.demo.model.dto.TitleWithYear;

@Repository
public interface MovieDao extends JpaRepository<Movie, Long>,JpaSpecificationExecutor<Movie>{

	List<Movie> findByTitle(String title);
	
	List<Movie> findByTitleIgnoreCase(String title);
	
	List<Movie> findByTitleLike(String title);
	
	List<Movie> findByGenreAndYear(String genre,Integer year);
	
	List<Movie> findByGenreOrderByYearDesc(String genre);
	
	List<Movie> findByGenreIn(Collection<String> genre);
	
	List<Movie> findByYearLessThan(Integer year);
	
	List<Movie> findByYearAfter(Integer year);
	
	@Query("select m from Movie m where m.id = ?1")
	Movie getMovieById(Long id);
	
	@Query("select m from Movie m where m.year=:year")
	List<Movie> getMovieByYear(Integer year);
	
	@Query("select m from Movie m")
	List<Movie> getAllMovies();
	
	@Modifying
	@Query("update Movie m set m.genre = :genre where m.id = :id")
	int updateMovieGenreById(Long id,String genre);
	
	@Modifying
	@Query("delete from Movie m where m.id = :id")
	int deleteMovieById(Long id);
	
	@Modifying
	@Query("insert into Movie(title,year,genre) values(:title,:year,:genre)")
	int insertMovie(String title,Integer year,String genre);
	
	@Query("select m from Movie m join movieDetail left join actors")
	List<Movie> getMoviesWithActors();
	
	@Query("select m.title AS title,m.year AS year from Movie m")
	List<TitleAndYear> getAllMovieTitle();
	
	@Query("select m.title as title from Movie m")
	List<TitleAndYear> getTitles();
	
	@Query("select m.title as title,m.year as year from Movie m")
	List<TitleWithYear> getTitleWithRecord();
	
	@Query("select m.movieDetail.details  from Movie m join movieDetail")
	List<String> getAllMovieDetails();
	
	@Query("select m from Movie m where m.title like %:title%")
	List<Movie> getMoviesByTitle(String title);
	
	@Query("select m from Movie m left join actors a where a.firstName like %:firstName%")
	List<Movie> getMoviesWithActor(String firstName);
	
	@Query("select m from Movie m left join actors a left join fetch directors where a.firstName like %:firstName%")
	List<Movie> getMoviesWithActorLazy(String firstName);
	
	@Query("select count(m) from Movie m")
	Long getTotalMovie();
	
	@Query("select m.genre from Movie m group by m.genre having count(m.genre)>=:genreCount")
	List<String> getAllGenreWithMovieCount(Integer genreCount);
	
	@Query("select distinct m.genre from Movie m")
	List<String> getAllMovieGenre(); 
	
	@Query("select m from Movie m order by m.year")
	List<Movie> getAllMovieOrderByYear();
	
	@Query("select m from Movie m limit :rowCount")
	List<Movie> getAllMovieLimit(int rowCount);
	
	@Query(value = "SELECT * FROM Movie",nativeQuery = true)
	List<Movie> getAllMovieWithNative();
	
	@Query("select count(m) from Movie m left join actors act where m.id = :movieId and act.id = :actorId")
	Long getMovieCountWithActor(Long movieId,Long actorId);
}