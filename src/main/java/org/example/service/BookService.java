package org.example.service;

import org.example.model.Book;
import org.example.repository.BookRepository;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;


public class BookService {
    private final List<Book> allBooks;
    private final Map<String, List<Book>> booksByAuthor;

    public BookService(BookRepository bookRepository) {
        this.allBooks = bookRepository.findAll();

        this.booksByAuthor = allBooks.stream()
                .collect(Collectors.groupingBy(Book::getAuthor));
    }


    public long getTotalBooksByAuthor(String author) {
        return booksByAuthor.getOrDefault(author, List.of()).size();
    }


    public Set<String> getAllAuthors() {
        return booksByAuthor.keySet();
    }

    public int getAllUniqueAuthors(){
        return booksByAuthor.keySet().size();
    }

    public List<String> getBookTitlesByAuthor(String author) {
        return booksByAuthor.getOrDefault(author, List.of()).stream()
                .map(Book::getTitle)
                .collect(Collectors.toList());
    }

    public List<Book> getBooksByRating(double rating) {
        return allBooks.stream()
                .filter(book -> book.getUserRating() == rating)
                .collect(Collectors.toList());
    }

    public Map<String, Integer> getBookPricesByAuthor(String author) {
        return booksByAuthor.getOrDefault(author, List.of()).stream()
                .collect(Collectors.toMap(Book::getTitle, Book::getPrice, (existing, replacement) -> existing)); // Handle duplicates
    }
}
