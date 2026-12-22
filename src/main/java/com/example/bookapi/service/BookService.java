package com.example.bookapi.service;

import com.example.bookapi.model.Book;

import java.util.List;

/**
 * Business layer contract. The Controller depends on this interface only.
 */
public interface BookService {

    List<Book> getAllBooks();

    Book addBook(Book book);

    void deleteBook(Long id);
}
