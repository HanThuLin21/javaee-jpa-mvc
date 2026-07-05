package com.turing.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.turing.demo.model.User;

@Repository
public interface UserDao extends JpaRepository<User, Long>{

	User findByUsername(String username);
}
