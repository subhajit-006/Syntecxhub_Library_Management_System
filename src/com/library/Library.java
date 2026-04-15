package com.library;

import java.util.ArrayList;
import java.util.List;

/**
 * The Library class manages the collection of books.
 * It provides methods to add, remove, search, update, and borrow/return books.
 * All book data is persisted to a file through the FileHandler class.
 * 
 * @author Library Management System
 * @version 1.0
 */
public class Library {
    
    private ArrayList<Book> books;
    private static final String SEPARATOR = "═══════════════════════════════════════════════════════════════════════";

    /**
     * Constructor for Library class.
     * Initializes the book list and loads existing books from file.
     */
    public Library() {
        this.books = FileHandler.loadBooks();
    }

    /**
     * Adds a new book to the library.
     * Validates all input fields and checks for duplicate ISBNs.
     * Saves the updated list to file.
     *
     * @param book The Book object to add
     * @return true if book was added successfully, false otherwise
     */
    public boolean addBook(Book book) {
        if (book == null) {
            System.err.println("✗ Error: Book cannot be null.");
            return false;
        }

        // Check for duplicate ISBN
        if (isbnExists(book.getIsbn())) {
            System.err.println("✗ Error: A book with ISBN " + book.getIsbn() + " already exists.");
            return false;
        }

        books.add(book);
        FileHandler.saveBooks(books);
        System.out.println("✓ Book added successfully!");
        return true;
    }

    /**
     * Removes a book from the library by ISBN.
     * Asks for user confirmation before removing.
     * Saves the updated list to file.
     *
     * @param isbn The ISBN of the book to remove
     * @return true if book was removed successfully, false otherwise
     */
    public boolean removeBook(String isbn) {
        Book bookToRemove = findByISBN(isbn);

        if (bookToRemove == null) {
            System.err.println("✗ Error: No book found with ISBN " + isbn);
            return false;
        }

        books.remove(bookToRemove);
        FileHandler.saveBooks(books);
        System.out.println("✓ Book removed successfully!");
        return true;
    }

    /**
     * Searches for books by title (partial match, case-insensitive).
     * Displays all matching books in a formatted table.
     *
     * @param title The title to search for
     * @return List of matching Book objects
     */
    public List<Book> searchByTitle(String title) {
        List<Book> results = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(book);
            }
        }

        displaySearchResults(results, "Title");
        return results;
    }

    /**
     * Searches for books by author (partial match, case-insensitive).
     * Displays all matching books in a formatted table.
     *
     * @param author The author to search for
     * @return List of matching Book objects
     */
    public List<Book> searchByAuthor(String author) {
        List<Book> results = new ArrayList<>();

        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                results.add(book);
            }
        }

        displaySearchResults(results, "Author");
        return results;
    }

    /**
     * Searches for books by genre (partial match, case-insensitive).
     * Displays all matching books in a formatted table.
     *
     * @param genre The genre to search for
     * @return List of matching Book objects
     */
    public List<Book> searchByGenre(String genre) {
        List<Book> results = new ArrayList<>();

        for (Book book : books) {
            if (book.getGenre().toLowerCase().contains(genre.toLowerCase())) {
                results.add(book);
            }
        }

        displaySearchResults(results, "Genre");
        return results;
    }

    /**
     * Displays all books in the library in a formatted table.
     * Shows a message if the library is empty.
     */
    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("\n✗ Library is empty. No books to display.");
            return;
        }

        System.out.println("\n" + SEPARATOR);
        System.out.println("                    ALL BOOKS IN LIBRARY");
        System.out.println(SEPARATOR);
        printTableHeader();
        System.out.println(SEPARATOR);

        for (Book book : books) {
            System.out.println(book);
        }

        System.out.println(SEPARATOR);
        System.out.println("Total books: " + books.size());
        System.out.println();
    }

    /**
     * Updates an existing book's details by ISBN.
     * Allows updating title, author, and genre.
     * Saves the updated list to file.
     *
     * @param isbn The ISBN of the book to update
     * @param newTitle New title (or original if unchanged)
     * @param newAuthor New author (or original if unchanged)
     * @param newGenre New genre (or original if unchanged)
     * @return true if book was updated successfully, false otherwise
     */
    public boolean updateBook(String isbn, String newTitle, String newAuthor, String newGenre) {
        Book bookToUpdate = findByISBN(isbn);

        if (bookToUpdate == null) {
            System.err.println("✗ Error: No book found with ISBN " + isbn);
            return false;
        }

        // Only update if provided value is not empty
        if (!newTitle.trim().isEmpty()) {
            bookToUpdate.setTitle(newTitle);
        }
        if (!newAuthor.trim().isEmpty()) {
            bookToUpdate.setAuthor(newAuthor);
        }
        if (!newGenre.trim().isEmpty()) {
            bookToUpdate.setGenre(newGenre);
        }

        FileHandler.saveBooks(books);
        System.out.println("✓ Book updated successfully!");
        return true;
    }

    /**
     * Marks a book as borrowed (unavailable).
     * Shows an error if the book is already borrowed.
     * Saves the updated list to file.
     *
     * @param isbn The ISBN of the book to borrow
     * @return true if book was borrowed successfully, false otherwise
     */
    public boolean borrowBook(String isbn) {
        Book book = findByISBN(isbn);

        if (book == null) {
            System.err.println("✗ Error: No book found with ISBN " + isbn);
            return false;
        }

        if (!book.isAvailable()) {
            System.err.println("✗ Error: This book is already borrowed by someone.");
            return false;
        }

        book.setAvailable(false);
        FileHandler.saveBooks(books);
        System.out.println("✓ Book borrowed successfully! Please return it soon.");
        return true;
    }

    /**
     * Marks a book as returned (available).
     * Shows an error if the book is already available.
     * Saves the updated list to file.
     *
     * @param isbn The ISBN of the book to return
     * @return true if book was returned successfully, false otherwise
     */
    public boolean returnBook(String isbn) {
        Book book = findByISBN(isbn);

        if (book == null) {
            System.err.println("✗ Error: No book found with ISBN " + isbn);
            return false;
        }

        if (book.isAvailable()) {
            System.err.println("✗ Error: This book is already available in the library.");
            return false;
        }

        book.setAvailable(true);
        FileHandler.saveBooks(books);
        System.out.println("✓ Book returned successfully! Thank you.");
        return true;
    }

    /**
     * Returns the total number of books in the library.
     *
     * @return The size of the books list
     */
    public int getTotalBooks() {
        return books.size();
    }

    /**
     * Returns the total number of available books.
     *
     * @return Count of books with isAvailable = true
     */
    public int getAvailableBooks() {
        int count = 0;
        for (Book book : books) {
            if (book.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the total number of borrowed books.
     *
     * @return Count of books with isAvailable = false
     */
    public int getBorrowedBooks() {
        return getTotalBooks() - getAvailableBooks();
    }

    /**
     * Finds a book by its ISBN.
     * Used internally for lookups.
     *
     * @param isbn The ISBN to search for
     * @return The Book object if found, null otherwise
     */
    private Book findByISBN(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    /**
     * Checks if an ISBN already exists in the library.
     *
     * @param isbn The ISBN to check
     * @return true if ISBN exists, false otherwise
     */
    private boolean isbnExists(String isbn) {
        return findByISBN(isbn) != null;
    }

    /**
     * Displays search results in a formatted table.
     * Shows a message if no results were found.
     *
     * @param results List of Book objects to display
     * @param searchType The type of search (Title, Author, Genre)
     */
    private void displaySearchResults(List<Book> results, String searchType) {
        System.out.println();

        if (results.isEmpty()) {
            System.out.println("✗ No books found for " + searchType + " search.");
            return;
        }

        System.out.println(SEPARATOR);
        System.out.println("           SEARCH RESULTS (" + searchType + ") - " + results.size() + " match(es)");
        System.out.println(SEPARATOR);
        printTableHeader();
        System.out.println(SEPARATOR);

        for (Book book : results) {
            System.out.println(book);
        }

        System.out.println(SEPARATOR);
        System.out.println();
    }

    /**
     * Prints the table header for book display.
     */
    private void printTableHeader() {
        System.out.printf("%-30s | %-25s | %-15s | %4s | %-13s | %s%n",
                "Title", "Author", "Genre", "Year", "ISBN", "Status");
    }
}
