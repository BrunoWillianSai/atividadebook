package com.example.bookapi.service;

import com.example.bookapi.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<Book> findAll();
    Optional<Book> findById(Long id);
    Book save(Book book);
    Book update(Long id, Book book);
    void delete(Long id);
}
