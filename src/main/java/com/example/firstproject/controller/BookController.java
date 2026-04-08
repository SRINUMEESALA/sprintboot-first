package com.example.firstproject.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;

import com.example.firstproject.model.Book;
import com.example.firstproject.model.Publisher;
import com.example.firstproject.service.BookServices;
import com.example.firstproject.service.BookH2Service;
import com.example.firstproject.service.BookJpaService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class BookController {
    BookServices bookServices = new BookServices();
    
    @Autowired
    private BookH2Service bookH2Service;

    @Autowired
    private BookJpaService bookJpaService;

    // Using simple class persistence
    @GetMapping("/books")
    public ArrayList<Book> getBooks() {
        // return bookServices.getBooks();
         return bookServices.getBooks();
    }

    @GetMapping("/book/{id}")
    public Book getBookById(@PathVariable("id") int id) {
        return bookServices.getBookById(id);
    }
    
    @PutMapping("book/{id}")
    public Book putMethodName(@PathVariable("id") int id, @RequestBody Book book) {
        return bookServices.updateBook(id, book);
    }

    @PostMapping("/book")
    public Book createBook(@RequestBody Book book) {
        Book createdBook = bookServices.createBook(book);
        return createdBook;
    }

    @DeleteMapping("book/{id}")
    public void deleteBook(@PathVariable("id") int id) {
        bookServices.deleteBook(id);
    }

    // using h2 database

    @GetMapping("/h2/books")
    public ArrayList<Book> getBooksH2() {
        return bookH2Service.getBooks();
    }

    @GetMapping("/h2/books/{id}")
    public Book getBookByIdH2(@PathVariable("id") int id) {
        return bookH2Service.getBookById(id);
    }

    @PostMapping("/h2/book")
    public Book createBookH2(@RequestBody Book book) {
        Book createdBook = bookH2Service.createBook(book);
        return createdBook;
    }

    @PutMapping("h2/book/{id}")
    public Book putMethodNameh2(@PathVariable("id") int id, @RequestBody Book book) {
        return bookH2Service.updateBook(id, book);
    }

    @DeleteMapping("h2/book/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBookH2(@PathVariable("id") int id) {
        bookH2Service.deleteBook(id);
    }

    // using jpa persistence

    @GetMapping("/jpa/h2/books")
    public ArrayList<Book> getBooksH2Jpa() {
        return bookJpaService.getBooks();
    }

    @GetMapping("/jpa/h2/books/{id}")
    public Book getBookByIdH2Jpa(@PathVariable("id") int id) {
        return bookJpaService.getBookById(id);
    }

    @PostMapping("/jpa/h2/book")
    public Book createBookH2Jpa(@RequestBody Book book) {
        return bookJpaService.createBook(book);
    }

    @PutMapping("jpa/h2/book/{id}")
    public Book updateBookH2Jpa(@PathVariable("id") int id, @RequestBody Book book) {
        return bookJpaService.updateBook(id, book);
    }

    @DeleteMapping("jpa/h2/book/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBookH2Jpa(@PathVariable("id") int id) {
        bookJpaService.deleteBook(id);
    }

    @GetMapping("/jpa/h2/books/{bookId}/publisher")
    public Publisher getBookPublisher(@PathVariable("bookId") int bookId) {
        return bookJpaService.getBookPublisher(bookId);
    }

}
