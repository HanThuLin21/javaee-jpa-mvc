package com.turing.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turing.demo.model.Director;

public interface DirectorDao extends JpaRepository<Director, Long>{

}
