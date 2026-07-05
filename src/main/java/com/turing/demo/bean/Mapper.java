package com.turing.demo.bean;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration.AccessLevel;
import org.modelmapper.convention.MatchingStrategies;
import org.modelmapper.spi.MatchingStrategy;
import org.springframework.stereotype.Component;

import com.turing.demo.model.Movie;
import com.turing.demo.model.MovieDetail;
import com.turing.demo.model.dto.MovieDetailDto;
import com.turing.demo.model.dto.MovieDto;


@Component
public class Mapper {

	ModelMapper mapper = new ModelMapper();
	
	public Mapper() {
		System.out.println("Mapper Initialized");
		this.mapper.getConfiguration().
		setFieldMatchingEnabled(true).setFieldAccessLevel(AccessLevel.PRIVATE).setMatchingStrategy(MatchingStrategies.LOOSE);
		
//		mapper.typeMap(MovieDetailDto.class, MovieDetail.class).
//		addMappings(mapper -> mapper.skip(MovieDetail::setMovie));
	}
	
	public <S,T> List<T> mapList(List<S> source,Class<T> targetClass){
		return source
				.stream()
				.map(element -> mapper.map(element, targetClass))
				.collect(Collectors.toList());
	}
	
	public <S,T> List<T> mapSet(Set<S> source,Class<T> targetClass){
		return source
				.stream()
				.map(element -> mapper.map(element, targetClass))
				.collect(Collectors.toList());
	}
	
	public <D> D map(Object source,Class<D> destinationType) {
		return this.mapper.map(source, destinationType);
	}
	
	public ModelMapper getMapper() {
		return this.mapper;
	}
}
