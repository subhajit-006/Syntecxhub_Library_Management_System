package com.library;

import java.util.Scanner;

/**
 * The Main class provides the command-line interface for the Library Management System.
 * It displays a menu-driven interface where users can interact with the library.
 * All user inputs are validated and appropriate library operations are called.
 * 
 * @author Library Management System
 * @version 1.0
 */
public class Main {
    
    private static Library library;
    private static Scanner scanner;
    private static final String MENU_SEPARATOR = "═══════════════════════════════════════════════";

    /**
     * Main method - entry point of the application.
     * Initializes the library and scanner, then starts the menu loop.
     *
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        library = new Library();
        scanner = new Scanner(System.in);

        displayWelcomeBanner();
        showLibraryStats();

        // Main menu loop
        while (true) {
            displayMainMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    removeBook();
                    break;
                case 3:
                    searchBooks();
                    break;
                case 4:
                    library.viewAllBooks();
                    break;
                case 5:
                    updateBook();
                    break;
                case 6:
                    borrowOrReturnBook();
                    break;
                case 7:
                    exitApplication();
                    break;
                default:
                    System.err.println("✗ Invalid choice. Please enter a number between 1 and 7.\n");
            }
        }
    }

    /**
     * Displays the welcome banner at application startup.
     */
    private static void displayWelcomeBanner() {
        System.out.println("\n" + MENU_SEPARATOR);
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println(MENU_SEPARATOR + "\n");
    }

    /**
     * Displays current library statistics.
     */
    private static void showLibraryStats() {
        int total = library.getTotalBooks();
        int available = library.getAvailableBooks();
        int borrowed = library.getBorrowedBooks();

        System.out.println("━━━━━━━━━━━━━━━━ LIBRARY STATISTICS ━━━━━━━━━━━━━━━━");
        System.out.println("Total Books:     " + total);
        System.out.println("Available:       " + available);
        System.out.println("Borrowed:        " + borrowed);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
    }

    /**
     * Displays the main menu options.
     */
    private static void displayMainMenu() {
        System.out.println(MENU_SEPARATOR);
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Search Book");
        System.out.println("4. View All Books");
        System.out.println("5. Update Book");
        System.out.println("6. Borrow / Return Book");
        System.out.println("7. Exit");
        System.out.println(MENU_SEPARATOR);
    }

    /**
     * Gets user's menu choice and validates input.
     * Handles invalid inputs gracefully.
     *
     * @return The user's valid choice (1-7)
     */
    private static int getUserChoice() {
        System.out.print("Enter your choice: ");
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            return choice;
        } catch (Exception e) {
            scanner.nextLine(); // Clear the invalid input
            return -1; // Return invalid choice
        }
    }

    /**
     * Handles the "Add Book" operation.
     * Prompts user for book details and validates all inputs before adding.
     */
    private static void addBook() {
        System.out.println("\n---------- ADD NEW BOOK ----------");

        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Enter author: ");
        String author = scanner.nextLine().trim();

        System.out.print("Enter genre: ");
        String genre = scanner.nextLine().trim();

        System.out.print("Enter publication year: ");
        int year;
        try {
            year = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } catch (Exception e) {
            scanner.nextLine(); // Clear the invalid input
            System.err.println("✗ Error: Please enter a valid year.");
            return;
        }

        System.out.print("Enter ISBN (13 digits): ");
        String isbn = scanner.nextLine().trim();

        // Validate all fields
        if (!Validator.validateAllFields(title, author, genre, year, isbn)) {
            return;
        }

        // Create and add book
        Book newBook = new Book(title, author, genre, year, isbn);
        library.addBook(newBook);
        System.out.println();
    }

    /**
     * Handles the "Remove Book" operation.
     * Prompts user for ISBN and asks for confirmation before removing.
     */
    private static void removeBook() {
        System.out.println("\n---------- REMOVE BOOK ----------");
        System.out.print("Enter ISBN of the book to remove: ");
        String isbn = scanner.nextLine().trim();

        if (!Validator.validateISBN(isbn)) {
            return;
        }

        // Ask for confirmation
        System.out.print("Are you sure? (y/n): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();

        if (confirmation.equals("y")) {
            library.removeBook(isbn);
        } else {
            System.out.println("✓ Operation cancelled.");
        }
        System.out.println();
    }

    /**
     * Handles the "Search Book" operation.
     * Provides submenu for searching by title, author, or genre.
     */
    private static void searchBooks() {
        System.out.println("\n---------- SEARCH BOOK ----------");
        System.out.println("1. Search by Title");
        System.out.println("2. Search by Author");
        System.out.println("3. Search by Genre");
        System.out.println("4. Back to Main Menu");
        System.out.print("Enter your choice: ");

        int choice;
        try {
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } catch (Exception e) {
            scanner.nextLine(); // Clear the invalid input
            System.err.println("✗ Invalid choice.");
            return;
        }

        switch (choice) {
            case 1:
                System.out.print("Enter title to search: ");
                String title = scanner.nextLine().trim();
                if (!Validator.validateNotEmpty(title, "Title")) return;
                library.searchByTitle(title);
                break;

            case 2:
                System.out.print("Enter author to search: ");
                String author = scanner.nextLine().trim();
                if (!Validator.validateNotEmpty(author, "Author")) return;
                library.searchByAuthor(author);
                break;

            case 3:
                System.out.print("Enter genre to search: ");
                String genre = scanner.nextLine().trim();
                if (!Validator.validateNotEmpty(genre, "Genre")) return;
                library.searchByGenre(genre);
                break;

            case 4:
                System.out.println();
                return;

            default:
                System.err.println("✗ Invalid choice.");
                return;
        }

        System.out.println();
    }

    /**
     * Handles the "Update Book" operation.
     * Prompts user for ISBN and new details to update.
     */
    private static void updateBook() {
        System.out.println("\n---------- UPDATE BOOK ----------");
        System.out.print("Enter ISBN of the book to update: ");
        String isbn = scanner.nextLine().trim();

        if (!Validator.validateISBN(isbn)) {
            return;
        }

        System.out.print("Enter new title (press Enter to skip): ");
        String newTitle = scanner.nextLine().trim();

        System.out.print("Enter new author (press Enter to skip): ");
        String newAuthor = scanner.nextLine().trim();

        System.out.print("Enter new genre (press Enter to skip): ");
        String newGenre = scanner.nextLine().trim();

        library.updateBook(isbn, newTitle, newAuthor, newGenre);
        System.out.println();
    }

    /**
     * Handles the "Borrow / Return Book" operation.
     * Provides submenu to choose between borrowing or returning a book.
     */
    private static void borrowOrReturnBook() {
        System.out.println("\n---------- BORROW / RETURN BOOK ----------");
        System.out.println("1. Borrow a Book");
        System.out.println("2. Return a Book");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");

        int choice;
        try {
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } catch (Exception e) {
            scanner.nextLine(); // Clear the invalid input
            System.err.println("✗ Invalid choice.");
            return;
        }

        switch (choice) {
            case 1:
                System.out.print("Enter ISBN of the book to borrow: ");
                String isbnBorrow = scanner.nextLine().trim();
                if (!Validator.validateISBN(isbnBorrow)) return;
                library.borrowBook(isbnBorrow);
                break;

            case 2:
                System.out.print("Enter ISBN of the book to return: ");
                String isbnReturn = scanner.nextLine().trim();
                if (!Validator.validateISBN(isbnReturn)) return;
                library.returnBook(isbnReturn);
                break;

            case 3:
                System.out.println();
                return;

            default:
                System.err.println("✗ Invalid choice.");
                return;
        }

        System.out.println();
    }

    /**
     * Handles the "Exit" operation.
     * Displays a goodbye message and closes the application.
     */
    private static void exitApplication() {
        System.out.println("\n" + MENU_SEPARATOR);
        System.out.println("Thank you for using Library Management System!");
        System.out.println("Goodbye!");
        System.out.println(MENU_SEPARATOR + "\n");
        scanner.close();
        System.exit(0);
    }
}
