package com.example.bookapi.repository;

import com.example.bookapi.model.Book;

import java.util.List;

/**
 * Data layer contract. The Service layer depends on this interface only.
 */
public interface BookRepository {

    List<Book> findAll();

    Book save(Book book);

    boolean deleteById(Long id);
}
