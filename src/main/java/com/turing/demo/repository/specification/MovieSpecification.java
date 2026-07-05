package com.turing.demo.repository.specification;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

import com.turing.demo.model.Actor;
import com.turing.demo.model.Director;
import com.turing.demo.model.Movie;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class MovieSpecification {
	//Root<T>root,CriteriaQuery<?> query,CriteriaBuilder builder
	public static Specification<Movie> getAllMovieInYear(long year){
		return(root,query,builder) -> {
			return builder.equal(root.get("year"), year);
		};
	}
	
	public static Specification<Movie> getMovieByYearGt(Long i){
		return new Specification<Movie>() {
			private static long serialVersionUID = 1L;
			
			@Override
			public @Nullable Predicate toPredicate(Root<Movie> root, CriteriaQuery<?> query,
					CriteriaBuilder criteriaBuilder) {
				return criteriaBuilder.gt(root.<Long>get("year"), i);
			}
		};
	}
	
	
	public static Specification<Movie> getAllMovieWithTitleAndYear(String title,Long year){
		return(root,query,builder) -> {
			List<Predicate> predicates = new ArrayList<>();
			if(title != null) {
				predicates.add(builder.equal(root.get("title"), title));
			}
			
			if(year != null) {
				predicates.add(builder.equal(root.get("year"), year));
			}
			
			return builder.or(predicates);
		};
		
	}
	
	
	public static Specification<Movie> getAllMovieWithActor(String actor){
		return(root,query,cb) -> {
			Join<Movie,Actor> actors = root.join("actors");
			return cb.like(actors.get("fullName"), "%"+actor+"%");
		};
	}
	
	public static Specification<Movie> getMovieWithActorAndDirector(String actor,String director){
		return(root,query,cb) -> {
			Join<Movie,Actor> actors = root.join("actors",JoinType.LEFT);
			Join<Movie,Director> directors = root.join("directors",JoinType.LEFT);
			List<Predicate> predicates = new ArrayList<>();
			 predicates.add(cb.like(actors.get("fullName"), "%"+actor+"%"));
			 predicates.add(cb.like(directors.get("fullName"), "%"+director+"%"));
			return cb.or(predicates);
		};
	}
	
	public static Specification<Movie> getAllMoviesOrderByYear(){
		return(root,query,cb) -> {
			query.orderBy(cb.asc(root.get("year")));
			return query.getRestriction();
		};
	}
	
//	public static Specification<String> getAllGenreWithMovieGt(long genreCount){
//		return(root,query,cb) -> {
//			query.groupBy(root.get("genre"));
//			query.having(cb.greaterThanOrEqualTo(cb.count(root.get("genre")), cb.literal(genreCount)));
//			return query.getGroupRestriction();
//		};
//	}
}
