package com.example.firstproject;

import java.util.*;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class BookController {
    BookServices bookServices = new BookServices();

    @GetMapping("/books")
    public ArrayList<Book> getBooks() {
        return bookServices.getBooks();
    }

    @GetMapping("/book/{id}")
    public Book getBookById(@PathVariable("id") int id) {
        return bookServices.getBookById(id);
    }

    @PostMapping("/book")
    public Book createBook(@RequestBody Book book) {
        Book createdBook = bookServices.createBook(book);
        return createdBook;
    }

    @PutMapping("book/{id}")
    public Book putMethodName(@PathVariable("id") int id, @RequestBody Book book) {
        return bookServices.updateBook(id, book);
    }

    @DeleteMapping("book/{id}")
    public void deleteBook(@PathVariable("id") int id) {
        bookServices.deleteBook(id);
    }

}
