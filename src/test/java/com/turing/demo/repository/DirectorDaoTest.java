package com.turing.demo.repository;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.demo.model.Address;
import com.turing.demo.model.Director;
import com.turing.demo.model.Gender;

@SpringBootTest
public class DirectorDaoTest {
	
	@Autowired
	private DirectorDao directorDao;
	
	@Test
	public void TestFindAll() {
		List<Director> directors = this.directorDao.findAll();
		directors.forEach(System.out::println);
	}

	//@Test
	public void TestSave() {
		Director director = new Director();
		director.setFirstName("James");
		director.setLastName("Cameron");
		director.setGender(Gender.Male);
		
		Date birthDay = new GregorianCalendar(1954, 8, 16).getTime();
		director.setBirthDay(birthDay);
		
		this.directorDao.save(director);
	}
	
	//@Test
	public void TestUpdate() {
		Optional<Director> result = this.directorDao.findById(1L);
		Director director = result.get();
		
		Address address = new Address();
		address.setCity("New York");
		address.setAddress("Broadway");
		
		director.setAddress(address);
		this.directorDao.save(director);
	}
}
