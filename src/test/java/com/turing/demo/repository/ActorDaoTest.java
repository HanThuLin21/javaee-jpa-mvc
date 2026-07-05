package com.turing.demo.repository;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.demo.model.Actor;
import com.turing.demo.model.Gender;

@SpringBootTest
public class ActorDaoTest {

	@Autowired
	private ActorDao actorDao;
	
	@Test
	public void TestFindAll() {
		List<Actor> actors = actorDao.findAll();
		actors.forEach(System.out::println);
	}
	
	@Test
	public void TestSave() {
		Actor actor = new Actor();
		
		actor.setFirstName("Robin");
		actor.setLastName("Wright");
		actor.setGender(Gender.Female);
		
		Date birthDay = new GregorianCalendar(1966, 4, 8).getTime();
		actor.setBirthDay(birthDay);
		
		this.actorDao.save(actor);
	}
	
}
