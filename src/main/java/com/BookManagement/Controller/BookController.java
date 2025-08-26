package com.BookManagement.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.BookManagement.Entity.Book;
import com.BookManagement.ServicesLayer.BookImpMentation;

@RestController
public class BookController {

	@Autowired
	private BookImpMentation bookImpMentation;

	@GetMapping("/get")
	public List<Book> getAll() {
		List<Book> getall = bookImpMentation.getall();
		return getall;
	}
	
	@GetMapping("/{id}")
	public Optional<Book> getBook(@PathVariable("id") Long id) {
		return bookImpMentation.getBookID(id);
	}
	
	

	@PostMapping("/save")
	public String createBook(@RequestBody Book book) {
		String saveData = bookImpMentation.saveData(book);
		return "Create" + saveData;

	}
	
	@DeleteMapping("/Book/{id}")
	public String deleteProduct(@PathVariable("id") Long id) {
	    bookImpMentation.deleteByBookId(id);
	    return "Product deleted successfully";
	}
	
	@PostMapping("/SignUp")
	public void CreateUser(@RequestBody User user)
	{
		bookImpMentation.SaveNewUser(user);
	}
}
