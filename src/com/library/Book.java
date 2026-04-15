package com.library;

import java.io.Serializable;


public class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String title;
    private String author;
    private String genre;
    private int year;
    private String isbn;
    private boolean isAvailable;


    public Book(String title, String author, String genre, int year, String isbn) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.year = year;
        this.isbn = isbn;
        this.isAvailable = true;
    }


    public String getTitle() {
        return title;
    }


    public void setTitle(String title) {
        this.title = title;
    }


    public String getAuthor() {
        return author;
    }


    public void setAuthor(String author) {
        this.author = author;
    }


    public String getGenre() {
        return genre;
    }


    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getYear() {
        return year;
    }


    public void setYear(int year) {
        this.year = year;
    }


    public String getIsbn() {
        return isbn;
    }

    /**
     * Sets the ISBN of the book.
     *
     * @param isbn The new ISBN
     */
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    /**
     * Checks if the book is available.
     *
     * @return true if the book is available, false otherwise
     */
    public boolean isAvailable() {
        return isAvailable;
    }

    /**
     * Sets the availability status of the book.
     *
     * @param available true if the book is available, false otherwise
     */
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    /**
     * Returns a formatted string representation of the book.
     * Displays all book information in a readable format.
     *
     * @return A formatted string with all book details
     */
    @Override
    public String toString() {
        return String.format(
            "%-30s | %-25s | %-15s | %4d | %-13s | %s",
            truncate(title, 28),
            truncate(author, 23),
            truncate(genre, 13),
            year,
            isbn,
            isAvailable ? "Available" : "Borrowed"
        );
    }

    /**
     * Helper method to truncate strings to a specified length.
     * Used for formatting table display.
     *
     * @param str    The string to truncate
     * @param length The maximum length
     * @return The truncated string
     */
    private String truncate(String str, int length) {
        if (str.length() > length) {
            return str.substring(0, length - 2) + "..";
        }
        return str;
    }
}
