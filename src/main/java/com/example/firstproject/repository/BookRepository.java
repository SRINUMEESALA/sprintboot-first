package com.example.firstproject.repository;

import java.util.*;

import com.example.firstproject.model.Book;

public interface BookRepository {

    ArrayList<Book> getBooks();

    Book getBookById(int id);

    Book createBook(Book book);

    Book updateBook(int id, Book book);

    void deleteBook(int id);
}
