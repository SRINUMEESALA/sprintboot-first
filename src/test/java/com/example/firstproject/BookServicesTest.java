package com.example.firstproject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.firstproject.model.Book;
import com.example.firstproject.service.BookServices;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BookServicesTest {

    private BookServices bookServices;

    @BeforeEach
    void setUp() {
        bookServices = new BookServices();
    }

    @Test
    void shouldReturnEmptyListWhenBookServiceNotCalled() {
        // When
        ArrayList<Book> books = bookServices.getBooks();

        // Then
        assertNotNull(books, "Books list should not be null");
        assertTrue(books.isEmpty(), "Books list should be empty when BookService() is not called");
    }

    @Test
    void shouldInitializeBooksCorrectlyWhenBookServiceCalled() {
        // When
        bookServices.BookService();
        ArrayList<Book> books = bookServices.getBooks();

        // Then
        assertNotNull(books, "Books list should not be null");
        assertFalse(books.isEmpty(), "Books list should not be empty after initialization");
    }

    @Test
    void shouldReturnAllFourBooksAfterInitialization() {
        // Given
        bookServices.BookService();

        // When
        ArrayList<Book> books = bookServices.getBooks();

        // Then
        assertEquals(4, books.size(), "Should return exactly 4 books after initialization");
    }

    @Test
    void shouldReturnBooksWithCorrectIds() {
        // Given
        bookServices.BookService();

        // When
        ArrayList<Book> books = bookServices.getBooks();

        // Then
        assertEquals(4, books.size(), "Should have 4 books");
        
        // Verify all expected IDs are present
        boolean hasId1 = books.stream().anyMatch(book -> book.getId() == 1);
        boolean hasId2 = books.stream().anyMatch(book -> book.getId() == 2);
        boolean hasId3 = books.stream().anyMatch(book -> book.getId() == 3);
        boolean hasId4 = books.stream().anyMatch(book -> book.getId() == 4);
        
        assertTrue(hasId1, "Should contain book with ID 1");
        assertTrue(hasId2, "Should contain book with ID 2");
        assertTrue(hasId3, "Should contain book with ID 3");
        assertTrue(hasId4, "Should contain book with ID 4");
    }

    @Test
    void shouldReturnBooksWithCorrectNames() {
        // Given
        bookServices.BookService();

        // When
        ArrayList<Book> books = bookServices.getBooks();

        // Then
        assertEquals(4, books.size(), "Should have 4 books");
        
        // Find and verify each book by ID
        Book book1 = books.stream().filter(b -> b.getId() == 1).findFirst().orElse(null);
        Book book2 = books.stream().filter(b -> b.getId() == 2).findFirst().orElse(null);
        Book book3 = books.stream().filter(b -> b.getId() == 3).findFirst().orElse(null);
        Book book4 = books.stream().filter(b -> b.getId() == 4).findFirst().orElse(null);
        
        assertNotNull(book1, "Book with ID 1 should exist");
        assertNotNull(book2, "Book with ID 2 should exist");
        assertNotNull(book3, "Book with ID 3 should exist");
        assertNotNull(book4, "Book with ID 4 should exist");
        
        assertEquals("The Great Gatsby", book1.GetName(), "Book 1 should have correct name");
        assertEquals("To Kill a Mockingbird", book2.GetName(), "Book 2 should have correct name");
        assertEquals("1984", book3.GetName(), "Book 3 should have correct name");
        assertEquals("Pride and Prejudice", book4.GetName(), "Book 4 should have correct name");
    }

    @Test
    void shouldReturnBooksWithCorrectImageUrls() {
        // Given
        bookServices.BookService();

        // When
        ArrayList<Book> books = bookServices.getBooks();

        // Then
        Book book1 = books.stream().filter(b -> b.getId() == 1).findFirst().orElse(null);
        Book book2 = books.stream().filter(b -> b.getId() == 2).findFirst().orElse(null);
        Book book3 = books.stream().filter(b -> b.getId() == 3).findFirst().orElse(null);
        Book book4 = books.stream().filter(b -> b.getId() == 4).findFirst().orElse(null);
        
        assertNotNull(book1, "Book with ID 1 should exist");
        assertNotNull(book2, "Book with ID 2 should exist");
        assertNotNull(book3, "Book with ID 3 should exist");
        assertNotNull(book4, "Book with ID 4 should exist");
        
        assertEquals("https://example.com/great-gatsby.jpg", book1.GetImageUrl(), "Book 1 should have correct image URL");
        assertEquals("https://example.com/to-kill-a-mockingbird.jpg", book2.GetImageUrl(), "Book 2 should have correct image URL");
        assertEquals("https://example.com/1984.jpg", book3.GetImageUrl(), "Book 3 should have correct image URL");
        assertEquals("https://example.com/pride-and-prejudice.jpg", book4.GetImageUrl(), "Book 4 should have correct image URL");
    }

    @Test
    void shouldReturnNewArrayListInstance() {
        // Given
        bookServices.BookService();

        // When
        ArrayList<Book> books1 = bookServices.getBooks();
        ArrayList<Book> books2 = bookServices.getBooks();

        // Then
        assertNotSame(books1, books2, "Each call to getBooks() should return a new ArrayList instance");
        assertEquals(books1.size(), books2.size(), "Both lists should have the same size");
    }

    @Test
    void shouldMaintainBookDataIntegrityAcrossMultipleCalls() {
        // Given
        bookServices.BookService();

        // When
        ArrayList<Book> books1 = bookServices.getBooks();
        ArrayList<Book> books2 = bookServices.getBooks();

        // Then
        assertEquals(4, books1.size(), "First call should return 4 books");
        assertEquals(4, books2.size(), "Second call should return 4 books");
        
        // Verify that the books have the same data
        for (int i = 0; i < books1.size(); i++) {
            Book b1 = books1.get(i);
            Book b2 = books2.stream()
                    .filter(b -> b.getId() == b1.getId())
                    .findFirst()
                    .orElse(null);
            
            assertNotNull(b2, "Book with ID " + b1.getId() + " should exist in second call");
            assertEquals(b1.GetName(), b2.GetName(), "Book names should match across calls");
            assertEquals(b1.GetImageUrl(), b2.GetImageUrl(), "Book image URLs should match across calls");
        }
    }
}
