package com.BookManagement.ServicesLayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

import com.BookManagement.Entity.Book;
import com.BookManagement.Repo.BookRepo;

@Service
public class BookImpMentation {

	@Autowired
	private BookRepo bookRepo;

	public List<Book> getall()
	{
		List<Book> findAll = bookRepo.findAll();
		return findAll;
	}
      
	public String saveData(Book e)
	{
		Book save = bookRepo.save(e);
		return" Your book "+ save.getName()+" succesfull added"; 
	}

	public Optional<Book> getBookID(Long id) {
		return bookRepo.findById(id);
	}


	public void deleteByBookId(Long id) {
		   bookRepo.deleteBookId(id);
	}

	

	public void SaveNewUser(User user) {
		
		
	}
}
