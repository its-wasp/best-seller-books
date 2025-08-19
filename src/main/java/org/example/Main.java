package org.example;

import org.example.repository.BookRepository;
import org.example.repository.CsvBookRepository;
import org.example.service.BookService;
import java.util.Map;

/**
 * [cite_start]The main driver class for the application[cite: 46].
 * It initializes the repository and service, and then demonstrates
 * the functionality by executing all the required tasks.
 */

public class Main {
    public static void main(String[] args) {
        // --- Dependency Injection ---
        // Create the repository to handle data access
        BookRepository repository = new CsvBookRepository();
        // Create the service and inject the repository
        BookService service = new BookService(repository);
        System.out.println("🚀 Book Analytics System Initialized! 🚀\n");

        // --- Execute and Display Task Results ---

        // Task 1: Total number of books by an author
        System.out.println("## Task 1: Total Books by 'George R. R. Martin' ##");
        System.out.println("Total books: " + service.getTotalBooksByAuthor("George R. R. Martin"));
        System.out.println("-------------------------------------------------");

        // Task 2: All the authors in the dataset
        System.out.println("\n## Task 2: All Unique Authors in the Dataset ##");
        service.getAllAuthors().stream().limit(10).forEach(System.out::println); // Display first 10 for brevity
        System.out.println("...and more.");
        System.out.println("-------------------------------------------------");

        // Task 3: Names of all the books by an author
        System.out.println("\n## Task 3: Book Titles by 'J.K. Rowling' ##");
        service.getBookTitlesByAuthor("J.K. Rowling").forEach(System.out::println);
        System.out.println("-------------------------------------------------");

        // Task 4: Classify with a user rating of 4.9
        System.out.println("\n## Task 4: Books with a User Rating of 4.9 ##");
        service.getBooksByRating(4.9).forEach(book -> System.out.println(book.getTitle() + " by " + book.getAuthor()));
        System.out.println("-------------------------------------------------");

        // Task 5: Price of all the books by an author
        System.out.println("\n## Task 5: Book Prices by 'Rick Riordan' ##");
        Map<String, Integer> bookPrices = service.getBookPricesByAuthor("Rick Riordan");
        bookPrices.forEach((title, price) -> System.out.println(title + ": $" + price));
        System.out.println("-------------------------------------------------");

        // Task 6: Total number of unique authors
        System.out.println("\n## Task 6: Total Unique Authors in the Dataset ##");
        System.out.println("Total unique authors: " + service.getAllUniqueAuthors());
        System.out.println("-------------------------------------------------");

    }
}