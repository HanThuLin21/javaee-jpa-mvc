package com.turing.demo.repository;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.demo.model.Book;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class BookDaoTest {

	@Autowired
	BookDao bookDao;
	
	@Test
	public void TestAllBook() {
		List<Book> books = this.bookDao.findAll();
		for(Book book: books) {
			System.out.println("Book" + book);
		}
		assertTrue(books.size() > 0);
	}
	
	//@Test
	public void TestFindById() {
		Optional<Book> book = this.bookDao.findById(5L);
		assertTrue(book.isPresent());
		
		Book data = book.get();
		System.out.println("Book "+ data);
	}
	
	@Test
	public void TestSaveBook() {
		 Book book = new Book();
		 book.setAuthor("Min Lwin");
		 book.setTitle("Java Spring OneStop");
		 book.setYear(2026);
		 this.bookDao.save(book);
	}
	
	//@Test
	public void TestUpdateBook() {
		Optional<Book> result = this.bookDao.findById(7L);
		if(result.isPresent()) {
			Book book = result.get();
			book.setYear(2025);
			this.bookDao.save(book);
		}
	}
	
	//@Test
	public void TestDeleteBook() {
		Optional<Book> result = this.bookDao.findById(8L);
		if(result.isPresent()) {
			this.bookDao.deleteById(8L);
		}
	
	}
}
