package com.turing.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turing.demo.model.MovieDetail;

public interface MovieDetailDao extends JpaRepository<MovieDetail, Long>{

}
