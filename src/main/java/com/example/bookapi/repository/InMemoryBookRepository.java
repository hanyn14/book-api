package com.example.bookapi.repository;

import com.example.bookapi.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Stores books in an in-memory List (no database needed).
 */
@Repository
public class InMemoryBookRepository implements BookRepository {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public synchronized List<Book> findAll() {
        return new ArrayList<>(books);
    }

    @Override
    public synchronized Book save(Book book) {
        book.setId(idGenerator.getAndIncrement());
        books.add(book);
        return book;
    }

    @Override
    public synchronized boolean deleteById(Long id) {
        return books.removeIf(b -> b.getId().equals(id));
    }
}
