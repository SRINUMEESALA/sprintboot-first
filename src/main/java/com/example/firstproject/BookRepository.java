package com.example.firstproject;

import java.util.*;

public interface BookRepository {

    ArrayList<Book> getBooks();

    Book getBookById(int id);

    Book createBook(Book book);

    Book updateBook(int id, Book book);

    void deleteBook(int id);
}
