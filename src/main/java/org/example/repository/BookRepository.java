package org.example.repository;

import org.example.model.Book;

import java.util.List;


public interface BookRepository {

    List<Book> findAll();
}
