package org.example.repository;

import org.example.config.ConfigLoader;
import org.example.model.Book;
import org.example.model.Genre;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class CsvBookRepository implements BookRepository {
    private final String csvFilePath;

    public CsvBookRepository() {
        this.csvFilePath = ConfigLoader.getProperty("dataset.path");
    }

    @Override
    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            br.readLine(); // Skip header
            String line;
            while ((line = br.readLine()) != null) {
                // Regex to handle commas inside book titles
                String[] values = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                if (values.length == 7) {
                    try {
                        Book book = new Book(
                                values[0].replace("\"", ""), // Title
                                values[1].replace("\"", ""), // Author
                                Double.parseDouble(values[2]), // User Rating
                                Integer.parseInt(values[3]), // Reviews
                                Integer.parseInt(values[4]), // Price
                                Integer.parseInt(values[5]), // Year
                                Genre.fromString(values[6].replace("\"", "")) // Genre
                        );
                        books.add(book);
                    } catch (NumberFormatException e) {
                        System.err.println("Skipping malformed line (number format error): " + line);
                    }
                } else {
                    System.err.println("Skipping malformed line (incorrect column count): " + line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return books;
    }
}