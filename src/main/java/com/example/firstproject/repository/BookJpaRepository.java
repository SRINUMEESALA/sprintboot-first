package com.example.firstproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.firstproject.model.Book;

@Repository
public interface BookJpaRepository extends JpaRepository<Book, Integer> {
    
}
 