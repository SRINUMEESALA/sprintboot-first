package com.example.firstproject.service;

import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.example.firstproject.model.Book;
import com.example.firstproject.model.Publisher;
import com.example.firstproject.repository.BookRepository;

public class BookServices implements BookRepository {
    private HashMap<Integer, Book> hmap = new HashMap<>();
    private int uniqueId = 1;

    public BookServices() {
        // Book b1 = new Book(uniqueId++, "The Great Gatsby", "https://example.com/great-gatsby.jpg");
        // Book b2 = new Book(uniqueId++, "To Kill a Mockingbird", "https://example.com/to-kill-a-mockingbird.jpg");
        // Book b3 = new Book(uniqueId++, "1984", "https://example.com/1984.jpg");
        // Book b4 = new Book(uniqueId++, "Pride and Prejudice", "https://example.com/pride-and-prejudice.jpg");
        // hmap.put(b1.getId(), b1);
        // hmap.put(b2.getId(), b2);
        // hmap.put(b3.getId(), b3);
        // hmap.put(b4.getId(), b4);
        Book b1 = new Book(uniqueId++, "The Great Gatsby", "https://example.com/great-gatsby.jpg",null);
        Book b2 = new Book(uniqueId++, "To Kill a Mockingbird", "https://example.com/to-kill-a-mockingbird.jpg", null);
        Book b3 = new Book(uniqueId++, "1984", "https://example.com/1984.jpg", null);
        Book b4 = new Book(uniqueId++, "Pride and Prejudice", "https://example.com/pride-and-prejudice.jpg", null);
        hmap.put(b1.getId(), b1);
        hmap.put(b2.getId(), b2);
        hmap.put(b3.getId(), b3);
        hmap.put(b4.getId(), b4);
    }

    @Override
    public ArrayList<Book> getBooks() {
        Collection<Book> books = hmap.values();
        return new ArrayList<>(books);
    }

    @Override
    public Book getBookById(int id) {
        if (!hmap.containsKey(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        }
        return hmap.get(id);
    }

    @Override
    public Book createBook(Book book) {
        int id = this.uniqueId;
        book.setId(id);
        hmap.put(this.uniqueId++, book);
        return getBookById(id);
    }

    @Override
    public Book updateBook(int id, Book book) {
        Book existingBook = hmap.get(id);
        if (existingBook == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Not found");
        }
        if (book.getName() != existingBook.getName()) {
            existingBook.setName(book.getName());
        }
        if (book.getImageUrl() != existingBook.getImageUrl()) {
            existingBook.setImageUrl(book.getImageUrl());
        }
        book.setId(id);
        hmap.put(id, existingBook);
        return getBookById(id);
    }

    @Override
    public void deleteBook(int id) {
        if (!hmap.containsKey(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        }
        hmap.remove(id);
        throw new ResponseStatusException(HttpStatus.NO_CONTENT, "Book deleted successfully");
    }

    @Override
    public Publisher getBookPublisher(int bookId) {
        // skip
        return null;
    }
}
