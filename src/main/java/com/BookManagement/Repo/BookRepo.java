package com.BookManagement.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.stereotype.Repository;

import com.BookManagement.Entity.Book;

import jakarta.transaction.Transactional;

@Repository
public interface BookRepo extends JpaRepository<Book, Long>{

    @Transactional
    @Query("DELETE FROM Book b WHERE b.id = :id")
    void deleteBookId(Long id);
}

