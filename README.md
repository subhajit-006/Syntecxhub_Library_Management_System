# Library Management System (Java)

A command-line Java application for managing library books. This system allows users to add, remove, search, update, and track the availability of books in a library.

## Features

✓ **Add Books** - Add new books with title, author, genre, year, and ISBN  
✓ **Remove Books** - Delete books by ISBN with confirmation  
✓ **Search Books** - Search by title, author, or genre (partial match support)  
✓ **View All Books** - Display all books in a formatted table  
✓ **Update Books** - Modify book details (title, author, genre)  
✓ **Borrow/Return** - Track book availability  
✓ **Data Persistence** - Automatic save/load from books.txt  
✓ **Input Validation** - ISBN, year, and text validation  
✓ **Error Handling** - Comprehensive error messages and edge cases  

## Project Structure

```
Library Management System/
├── src/
│   └── com/library/
│       ├── Book.java           # Book data class
│       ├── Library.java        # Core library logic
│       ├── FileHandler.java    # File I/O operations
│       ├── Validator.java      # Input validation
│       └── Main.java           # CLI interface
├── bin/                        # Compiled class files (auto-generated)
├── books.txt                   # Data storage file (auto-generated)
├── pom.xml                     # Maven configuration
├── run.bat                     # Windows compile & run script
├── compile.bat                 # Windows compile-only script
└── README.md                   # This file
```

## System Requirements

- **Java**: JDK 11 or higher
- **OS**: Windows, Linux, or macOS
- **Build Tool**: Maven (optional) or javac (included with JDK)

## Installation & Setup

### Option 1: Using compile.bat (Windows)

```bash
# Navigate to project directory
cd "Library Management System"

# Compile the project
compile.bat
```

### Option 2: Using run.bat (Windows - Compile & Run)

```bash
# Navigate to project directory
cd "Library Management System"

# Compile and run in one command
run.bat
```

### Option 3: Using javac directly (All platforms)

```bash
# Navigate to project directory
cd "Library Management System"

# Create bin directory
mkdir bin

# Compile all Java files
javac -d bin src/com/library/*.java

# Run the application
cd bin
java com.library.Main
```

### Option 4: Using Maven (All platforms)

```bash
# Navigate to project directory
cd "Library Management System"

# Compile
mvn clean compile

# Package as JAR
mvn package

# Run the JAR
java -jar target/library-system.jar
```

## Usage Guide

### Running the Application

After compilation, run the application:

**Windows (from project root):**
```
cd bin
java com.library.Main
```

**Linux/macOS:**
```
cd bin
java com.library.Main
```

### Main Menu

```
═══════════════════════════════════════════════
   LIBRARY MANAGEMENT SYSTEM
═══════════════════════════════════════════════

────── LIBRARY STATISTICS ──────
Total Books:     0
Available:       0
Borrowed:        0
─────────────────────────────────

═══════════════════════════════════════════════
1. Add Book
2. Remove Book
3. Search Book
4. View All Books
5. Update Book
6. Borrow / Return Book
7. Exit
═══════════════════════════════════════════════
Enter your choice:
```

### Feature Details

#### 1. Add Book
- Enter book title (non-empty)
- Enter author name (non-empty)
- Enter genre (non-empty)
- Enter publication year (1000-2025)
- Enter ISBN (exactly 13 numeric digits)
- ISBN must be unique (no duplicates allowed)

Example:
```
Enter title: The Great Gatsby
Enter author: F. Scott Fitzgerald
Enter genre: Classic Fiction
Enter publication year: 1925
Enter ISBN (13 digits): 9780743273565
```

#### 2. Remove Book
- Enter ISBN of the book to remove
- Confirm deletion with "y/n" prompt

#### 3. Search Book
Choose search type:
- Search by Title (partial match, case-insensitive)
- Search by Author (partial match, case-insensitive)
- Search by Genre (partial match, case-insensitive)

Example:
```
Search results show matching books in a formatted table
```

#### 4. View All Books
Displays all books in library in a formatted table:
```
═════════════════════════════════════════════════════════════════════════
                     ALL BOOKS IN LIBRARY
═════════════════════════════════════════════════════════════════════════
Title                          | Author                    | Genre           | Year | ISBN          | Status
═════════════════════════════════════════════════════════════════════════
The Great Gatsby               | F. Scott Fitzgerald       | Classic         | 1925 | 9780743273565 | Available
To Kill a Mockingbird          | Harper Lee                | Classic         | 1960 | 9780061120084 | Borrowed
═════════════════════════════════════════════════════════════════════════
Total books: 2
```

#### 5. Update Book
- Enter ISBN of book to update
- Enter new title (press Enter to skip)
- Enter new author (press Enter to skip)
- Enter new genre (press Enter to skip)

#### 6. Borrow / Return Book
- **Borrow**: Mark a book as unavailable (status changes to "Borrowed")
- **Return**: Mark a book as available again (status changes to "Available")
- Shows error if book is already borrowed/available

#### 7. Exit
Closes the application gracefully.

## Data Storage

### books.txt Format

The application stores all data in `books.txt` in the project root directory.

**File Format:**
```
title|author|genre|year|isbn|isAvailable
The Great Gatsby|F. Scott Fitzgerald|Classic Fiction|1925|9780743273565|true
To Kill a Mockingbird|Harper Lee|Classic Fiction|1960|9780061120084|false
```

**Notes:**
- Each book is stored on a separate line
- Fields are separated by pipe character (|)
- Boolean values are lowercase (true/false)
- File is auto-created on first run
- File is updated after every add/remove/update/borrow/return operation

## Validation Rules

### ISBN Validation
- Must be exactly 13 characters
- Must contain only numeric digits (0-9)
- Uniqueness is enforced (no duplicate ISBNs)

Example valid ISBNs:
```
9780743273565
9780061120084
9780061120085
```

### Year Validation
- Must be between 1000 and 2025
- Must be a valid integer

### Text Fields (Title, Author, Genre)
- Cannot be empty
- Leading/trailing whitespace is trimmed
- Case-insensitive search support

## Class Descriptions

### Book.java
Represents a single book in the library.
- **Fields**: title, author, genre, year, isbn, isAvailable
- **Methods**: Getters/setters, toString()
- **Features**: Implements Serializable, formatted display

### Library.java
Core business logic for library operations.
- **Methods**:
  - `addBook(Book)` - Add a new book
  - `removeBook(String isbn)` - Remove by ISBN
  - `searchByTitle(String)` - Search books by title
  - `searchByAuthor(String)` - Search books by author
  - `searchByGenre(String)` - Search books by genre
  - `viewAllBooks()` - Display all books
  - `updateBook()` - Modify book details
  - `borrowBook(String isbn)` - Mark as borrowed
  - `returnBook(String isbn)` - Mark as returned
  - `getAvailableBooks()` - Count available books
  - `getBorrowedBooks()` - Count borrowed books

### FileHandler.java
Manages persistent storage of book data.
- **Methods**:
  - `loadBooks()` - Load from books.txt
  - `saveBooks()` - Save to books.txt
  - `fileExists()` - Check if file exists
- **Features**: Auto-creates file, handles IOException

### Validator.java
Validates user input across the application.
- **Methods**:
  - `validateISBN(String)` - Validate 13-digit ISBN
  - `validateYear(int)` - Validate year (1000-2025)
  - `validateNotEmpty(String, String)` - Validate non-empty strings
  - `validateAllFields()` - Comprehensive validation

### Main.java
Command-line interface and user interaction.
- **Features**:
  - Menu-driven interface
  - User input handling
  - Error message display
  - Library statistics display
  - Graceful exit handling

## Error Handling

The application handles various error scenarios:

| Error | Handling |
|-------|----------|
| Invalid ISBN format | Shows error message, requests re-entry |
| Invalid year range | Shows error message with valid range |
| Empty text fields | Shows field name, requests re-entry |
| Duplicate ISBN | Prevents insertion, shows error |
| Book not found | Shows error with ISBN searched |
| File I/O errors | Catches and displays error message |
| Invalid menu choice | Shows message, returns to menu |
| Already borrowed/available book | Shows appropriate error |

## Example Workflow

```
1. Application starts → Loads existing books from books.txt
2. User sees library statistics
3. User selects "1. Add Book"
4. User enters book details (with validation)
5. Book is added to library and saved to books.txt
6. Library statistics are updated
7. User can repeat operations or exit
8. On exit, all data is persisted to books.txt
```

## Code Quality Features

✓ **Javadoc Comments** - All classes and methods documented
✓ **Java Conventions** - PascalCase (classes), camelCase (methods/variables)
✓ **Error Handling** - Try-catch for all I/O operations
✓ **Collections** - ArrayList with proper iteration
✓ **Constants** - No magic numbers/strings
✓ **Input Validation** - All user inputs validated
✓ **Edge Cases** - Handles empty library, duplicate data, etc.

## Compilation Issues & Solutions

### Issue: "javac is not recognized"
**Solution**: Ensure Java JDK is installed and JAVA_HOME is set in environment variables.

### Issue: "Cannot find symbol"
**Solution**: Ensure you're in the correct directory and using the correct package structure.

### Issue: "books.txt not found"
**Solution**: Run the application with -c or from the correct directory. File auto-creates on first run.

### Issue: "Class not found"
**Solution**: Ensure compilation was successful and you're running from the `bin` directory.

## Testing the System

### Test Case 1: Add Book
```
1. Select "1. Add Book"
2. Enter: Title="1984", Author="George Orwell", Genre="Dystopian", Year=1949, ISBN="9780451524935"
3. Verify: Book appears in "View All Books"
```

### Test Case 2: Search & Validation
```
1. Try adding book with invalid ISBN (less than 13 digits)
2. Try adding book with invalid year (2030)
3. Try adding duplicate ISBN
4. Verify: All errors handled properly
```

### Test Case 3: Persistence
```
1. Add a book
2. Exit application
3. Reopen application
4. Verify: Book is still in library
```

### Test Case 4: Borrow/Return
```
1. Add a book
2. Borrow the book (status changes to "Borrowed")
3. Try to borrow again (should show error)
4. Return the book (status changes to "Available")
```

## Future Enhancement Ideas

- Database integration (MySQL/PostgreSQL)
- User authentication
- Reservation system
- Due dates for borrowed books
- Fine calculation
- Multi-user support
- Book reviews/ratings
- Export to CSV/PDF
- GUI version (Swing/JavaFX)

## License

This project is provided as-is for educational purposes.

## Contact & Support

For issues, questions, or suggestions, please refer to the inline code documentation.

---

**Last Updated**: April 2026  
**Version**: 1.0  
**Status**: Production Ready
