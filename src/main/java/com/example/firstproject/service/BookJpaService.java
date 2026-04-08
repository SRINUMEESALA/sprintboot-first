package com.example.firstproject.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.firstproject.model.Book;
import com.example.firstproject.repository.BookJpaRepository;
import com.example.firstproject.repository.BookRepository;

@Service
public class BookJpaService implements BookRepository {
    
    @Autowired
    private BookJpaRepository bookJpaRepository;

    @Override
    public ArrayList<Book> getBooks() {
        try {
            List<Book> books = bookJpaRepository.findAll();
            ArrayList<Book> bookList = new ArrayList<>(books);
            return bookList;
        } catch (Exception e) {
            System.out.println(e);
           throw new RuntimeException("Error fetching books");
        }
    }

    @Override
    public Book getBookById(int id) {
        // try {
        //     Book book = db.queryForObject("select * from book where id = ?", new BookRowMapper(), id);
        //     return book;
        // } catch (Exception e) {
        //     System.out.println(e);
        //     throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        // }
        return null;
    }

    @Override
    public Book createBook(Book book) {
        // try {
        //     db.update("insert into book (name, imageUrl) values (?, ?)", book.getName(), book.getImageUrl());
        //     Book createdBook = db.queryForObject("select * from book where name = ? and imageUrl = ?", new BookRowMapper(), book.getName(), book.getImageUrl());
        //     return createdBook;
        // } catch (Exception e) {
        //     System.out.println(e);
        //     throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error creating book");
        // }
        return null;
    }

    @Override
    public Book updateBook(int id, Book book) {
        // try {
        //     StringBuilder query = new StringBuilder("update book set ");
        //     ArrayList<Object> params = new ArrayList<>();
        //     if(book.getName()!=null){
        //         query.append("name = ?, ");
        //         params.add(book.getName());
        //     }
        //     if(book.getImageUrl()!=null){
        //         query.append("imageUrl = ?, ");
        //         params.add(book.getImageUrl());
        //     }
        //     query.setLength(query.length()-2);
        //     query.append(" where id = ?");
        //     params.add(id);
        //     db.update(query.toString(), params.toArray());
        //     Book updatedBook = db.queryForObject("select * from book where id = ?", new BookRowMapper(), id);
        //     return updatedBook;
        // } catch (Exception e) {
        //     System.out.println(e);
        //     throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error updating book");
        // }

        return null;
    }

    @Override
    public void deleteBook(int id) {
        // try {
        //     db.update("delete from book where id = ?", id);
        // } catch (Exception e) {
        //     System.out.println(e);
        //     throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Error deleting book");
        // }
        return;
    }

}
