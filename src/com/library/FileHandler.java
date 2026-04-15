package com.library;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * The FileHandler class manages all file I/O operations for the library system.
 * It handles saving and loading book data to/from a text file.
 * Each book is stored as a delimited record with fields separated by "|".
 * 
 * @author Library Management System
 * @version 1.0
 */
public class FileHandler {
    
    private static final String BOOKS_FILE = "books.txt";
    private static final String DELIMITER = "|";

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private FileHandler() {
    }

    /**
     * Loads all books from the books.txt file.
     * If the file doesn't exist, it creates a new one and returns an empty list.
     * Each line in the file represents one book with fields separated by "|".
     * Format: title|author|genre|year|isbn|isAvailable
     *
     * @return An ArrayList of Book objects loaded from file, or empty list if file doesn't exist
     */
    public static ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();
        File file = new File(BOOKS_FILE);

        try {
            // Create file if it doesn't exist
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("✓ Created new books.txt file.");
                return books;
            }

            // Read from existing file
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;

                while ((line = reader.readLine()) != null) {
                    if (!line.trim().isEmpty()) {
                        Book book = parseBookFromLine(line);
                        if (book != null) {
                            books.add(book);
                        }
                    }
                }
            }
            System.out.println("✓ Loaded " + books.size() + " book(s) from file.");

        } catch (FileNotFoundException e) {
            System.err.println("✗ File not found: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("✗ Error reading file: " + e.getMessage());
        }

        return books;
    }

    /**
     * Saves all books to the books.txt file.
     * Overwrites existing file. Each book is saved on a separate line.
     * Format: title|author|genre|year|isbn|isAvailable
     *
     * @param books The ArrayList of Book objects to save
     * @return true if save was successful, false otherwise
     */
    public static boolean saveBooks(ArrayList<Book> books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKS_FILE))) {
            for (Book book : books) {
                String line = formatBookToLine(book);
                writer.write(line);
                writer.newLine();
            }
            return true;

        } catch (IOException e) {
            System.err.println("✗ Error saving books to file: " + e.getMessage());
            return false;
        }
    }

    /**
     * Converts a Book object to a delimited string for file storage.
     *
     * @param book The Book object to format
     * @return A formatted string with fields separated by "|"
     */
    private static String formatBookToLine(Book book) {
        return book.getTitle() + DELIMITER
                + book.getAuthor() + DELIMITER
                + book.getGenre() + DELIMITER
                + book.getYear() + DELIMITER
                + book.getIsbn() + DELIMITER
                + book.isAvailable();
    }

    /**
     * Parses a delimited string from file into a Book object.
     * Expects format: title|author|genre|year|isbn|isAvailable
     *
     * @param line The formatted string to parse
     * @return A Book object, or null if parsing fails
     */
    private static Book parseBookFromLine(String line) {
        try {
            String[] parts = line.split("\\|");

            if (parts.length != 6) {
                System.err.println("✗ Invalid line format in file: " + line);
                return null;
            }

            String title = parts[0];
            String author = parts[1];
            String genre = parts[2];
            int year = Integer.parseInt(parts[3]);
            String isbn = parts[4];
            boolean isAvailable = Boolean.parseBoolean(parts[5]);

            Book book = new Book(title, author, genre, year, isbn);
            book.setAvailable(isAvailable);

            return book;

        } catch (NumberFormatException e) {
            System.err.println("✗ Error parsing year in line: " + line);
            return null;
        } catch (Exception e) {
            System.err.println("✗ Error parsing book from line: " + e.getMessage());
            return null;
        }
    }

    /**
     * Checks if the books file exists.
     *
     * @return true if books.txt exists, false otherwise
     */
    public static boolean fileExists() {
        return new File(BOOKS_FILE).exists();
    }
}
