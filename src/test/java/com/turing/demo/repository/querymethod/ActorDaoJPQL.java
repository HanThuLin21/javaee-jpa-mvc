package com.turing.demo.repository.querymethod;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.demo.repository.ActorDao;

import jakarta.transaction.Transactional;

@Rollback(false)
@SpringBootTest
public class ActorDaoJPQL {

	@Autowired
	private ActorDao actorDao;
	
	@Test
	@Transactional
	public void getGender() {
		List<String> genders = this.actorDao.getAllGender();
		for(String gender: genders) {
			System.err.println(gender);
		}
	}
}
