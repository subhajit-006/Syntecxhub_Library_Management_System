package com.library;

/**
 * The Validator class provides validation utilities for library data.
 * It includes methods for validating ISBN, year, and non-empty strings.
 * All validation methods include error messaging.
 * 
 * @author Library Management System
 * @version 1.0
 */
public class Validator {
    
    private static final int MIN_YEAR = 1000;
    private static final int MAX_YEAR = 2025;
    private static final int ISBN_LENGTH = 13;

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private Validator() {
    }

    /**
     * Validates that an ISBN is exactly 13 numeric digits.
     * Prints error message if validation fails.
     *
     * @param isbn The ISBN string to validate
     * @return true if ISBN is valid, false otherwise
     */
    public static boolean validateISBN(String isbn) {
        if (isbn == null || isbn.isEmpty()) {
            System.err.println("✗ Error: ISBN cannot be empty.");
            return false;
        }

        if (isbn.length() != ISBN_LENGTH) {
            System.err.println("✗ Error: ISBN must be exactly 13 digits. You entered: " + isbn.length() + " digits.");
            return false;
        }

        if (!isbn.matches("\\d{13}")) {
            System.err.println("✗ Error: ISBN must contain only numeric digits.");
            return false;
        }

        return true;
    }

    /**
     * Validates that a publication year is between 1000 and 2025.
     * Prints error message if validation fails.
     *
     * @param year The year to validate
     * @return true if year is valid, false otherwise
     */
    public static boolean validateYear(int year) {
        if (year < MIN_YEAR || year > MAX_YEAR) {
            System.err.println("✗ Error: Year must be between " + MIN_YEAR + " and " + MAX_YEAR + ". You entered: " + year);
            return false;
        }
        return true;
    }

    /**
     * Validates that a string is not empty or contains only whitespace.
     * Prints error message if validation fails.
     * Used for title, author, and genre fields.
     *
     * @param input The string to validate
     * @param fieldName The name of the field being validated (for error message)
     * @return true if the string is not empty, false otherwise
     */
    public static boolean validateNotEmpty(String input, String fieldName) {
        if (input == null || input.trim().isEmpty()) {
            System.err.println("✗ Error: " + fieldName + " cannot be empty.");
            return false;
        }
        return true;
    }

    /**
     * Validates all required book fields together.
     * Performs comprehensive validation for adding/updating books.
     *
     * @param title The book title
     * @param author The book author
     * @param genre The book genre
     * @param year The publication year
     * @param isbn The ISBN
     * @return true if all validations pass, false otherwise
     */
    public static boolean validateAllFields(String title, String author, String genre, int year, String isbn) {
        return validateNotEmpty(title, "Title")
                && validateNotEmpty(author, "Author")
                && validateNotEmpty(genre, "Genre")
                && validateYear(year)
                && validateISBN(isbn);
    }
}
