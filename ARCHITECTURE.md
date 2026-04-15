# Code Architecture & Design Documentation

## System Overview

The Library Management System follows a **layered architecture** with clear separation of concerns:

```
┌─────────────────────────────────────────┐
│         Main.java (User Interface)      │
│    (CLI menu, user input, display)      │
├─────────────────────────────────────────┤
│  Library.java (Business Logic Layer)    │
│  (operations, search, availability)     │
├─────────────────────────────────────────┤
│    Book.java (Data Model)               │
│    (book entity, properties)            │
├─────────────────────────────────────────┤
│ FileHandler.java (Persistence Layer)    │
│ (read/write to books.txt)               │
├─────────────────────────────────────────┤
│  Validator.java (Validation Layer)      │
│  (data validation, error checking)      │
└─────────────────────────────────────────┘
```

## Class Responsibilities

### 1. Book.java (Entity Class)

**Purpose**: Represents a single book with its properties

**Key Features**:
- **Serializable**: Can be saved/loaded from files
- **Immutable constructor**: Values set at creation
- **Getter/Setter methods**: Controlled access to properties
- **toString() override**: Custom formatted display

**Fields**:
```java
private String title;          // Book title
private String author;         // Author name
private String genre;          // Genre classification
private int year;              // Publication year
private String isbn;           // 13-digit identifier
private boolean isAvailable;   // Availability status
```

**Design Decision**: 
- Implements `Serializable` for future database integration
- Properties are private with public accessors for encapsulation
- `truncate()` helper method for formatted table display

---

### 2. Validator.java (Utility Class)

**Purpose**: Centralized validation logic for all input

**Key Features**:
- **Static methods**: No instantiation needed
- **Comprehensive error messages**: User-friendly feedback
- **Chained validation**: `validateAllFields()` for batch validation
- **Consistent feedback**: All methods print errors uniformly

**Validation Methods**:
```java
validateISBN(String isbn)           // 13 numeric digits
validateYear(int year)              // 1000-2025 range
validateNotEmpty(String, String)    // Non-empty strings
validateAllFields(...)              // Complete validation
```

**Design Decision**:
- Private constructor prevents instantiation (utility pattern)
- Constants for magic numbers (ISBN_LENGTH, MIN_YEAR, MAX_YEAR)
- Error messages printed directly for immediate user feedback
- Validation returns boolean for programmatic control flow

---

### 3. FileHandler.java (I/O Layer)

**Purpose**: Manage all file operations and data persistence

**Key Features**:
- **Automatic file creation**: Creates books.txt if missing
- **Line-based format**: Simple pipe-delimited storage
- **Try-catch handling**: Catches IOException and FileNotFoundException
- **Atomic operations**: Save/load operations are complete or fail

**File Format**:
```
title|author|genre|year|isbn|isAvailable
The Great Gatsby|F. Scott Fitzgerald|Classic|1925|9780743273565|true
```

**Parsing Logic**:
```
Split by pipe "|" delimiter
Parse year as integer
Parse isAvailable as boolean
Create Book object with parsed values
```

**Design Decision**:
- Text format (not binary) for human readability and debugging
- Pipe delimiter chosen to avoid common characters in titles
- Static methods - stateless file operations
- Robust error handling with meaningful messages

---

### 4. Library.java (Business Logic)

**Purpose**: Implement library operations and system rules

**Core Operations**:

| Method | Purpose | Validation |
|--------|---------|-----------|
| `addBook()` | Add new book | Check duplicate ISBN |
| `removeBook()` | Delete by ISBN | Check existence |
| `searchByTitle()` | Find books | Partial, case-insensitive |
| `searchByAuthor()` | Find books | Partial, case-insensitive |
| `searchByGenre()` | Find books | Partial, case-insensitive |
| `viewAllBooks()` | Display all | Format table |
| `updateBook()` | Modify details | Check ISBN exists |
| `borrowBook()` | Mark unavailable | Check availability |
| `returnBook()` | Mark available | Check if borrowed |

**Key Methods**:

```java
// Internal lookup
private Book findByISBN(String isbn)    // O(n) search
private boolean isbnExists(String isbn) // Quick existence check

// Display helpers
private void displaySearchResults()     // Format results
private void printTableHeader()         // Consistent formatting
```

**Design Decision**:
- ArrayList for simple, in-memory storage
- Linear search (O(n)) acceptable for small libraries
- Private helper methods for common patterns
- Automatic file save after every modification
- Statistics methods for dashboard display

---

### 5. Main.java (User Interface)

**Purpose**: Provide menu-driven CLI interface

**Architecture**:

```
main()
  ├─ displayWelcomeBanner()
  ├─ showLibraryStats()
  └─ Main Loop
      ├─ displayMainMenu()
      ├─ getUserChoice()
      └─ Switch(choice)
          ├─ case 1: addBook()
          ├─ case 2: removeBook()
          ├─ case 3: searchBooks()
          ├─ case 4: viewAllBooks()
          ├─ case 5: updateBook()
          ├─ case 6: borrowOrReturnBook()
          └─ case 7: exitApplication()
```

**Input Handling**:

```java
// Safe input retrieval
int getUserChoice() {
    try {
        int choice = scanner.nextInt();
        scanner.nextLine();  // Consume newline
        return choice;
    } catch (InputMismatchException e) {
        scanner.nextLine();  // Clear buffer
        return -1;           // Invalid signal
    }
}
```

**Design Decision**:
- Submenu pattern for complex operations (search, borrow/return)
- Confirmation prompts for destructive operations (delete)
- Immediate field validation after input
- Clear error messages for user misunderstanding

---

## Data Flow Diagrams

### Add Book Flow
```
User Input (Main.java)
    ↓
Validation (Validator.java)
    ↓
Create Book Object
    ↓
Add to Library (Library.java)
    ↓
Save to File (FileHandler.java)
    ↓
Display Success Message
```

### Search Book Flow
```
User Input (Main.java)
    ↓
Library Search Method
    ├─ searchByTitle()
    ├─ searchByAuthor()  ← Create result list from ArrayList
    └─ searchByGenre()
    ↓
Format Results (Library.java)
    ↓
Display Table (Main.java)
```

### Borrow/Return Flow
```
User Input (ISBN)
    ↓
Find Book (Library.java → findByISBN)
    ↓
Check Current Status
    ├─ If Available → Can Borrow
    └─ If Borrowed → Cannot Borrow
    ↓
Update Status (Book.setAvailable)
    ↓
Save to File (FileHandler.java)
    ↓
Display Result
```

---

## Design Patterns Used

### 1. **Utility Class Pattern** (Validator)
```java
public class Validator {
    private Validator() {}  // Prevent instantiation
    public static boolean validate...()  // Static methods
}
```

### 2. **Layered Architecture**
```
Presentation (Main) → Business (Library) → Data (FileHandler)
                              ↓
                          Validation (Validator)
```

### 3. **Model-Driven Design**
- Book class encapsulates all book data
- All operations work through Book objects
- No scattered primitives or loose data

### 4. **Delegation Pattern**
- Main delegates to Library for business logic
- Library delegates to FileHandler for persistence
- Library delegates to Validator for validation

### 5. **Null Checks Pattern**
```java
if (book == null) {
    System.err.println("Error message");
    return false;
}
```

---

## Error Handling Strategy

### Try-Catch Blocks

**File Operations** (FileHandler):
```java
try {
    // File I/O operation
} catch (FileNotFoundException e) {
    // Handle missing file
} catch (IOException e) {
    // Handle read/write error
}
```

**User Input** (Main):
```java
try {
    int choice = scanner.nextInt();
} catch (InputMismatchException e) {
    scanner.nextLine();  // Clear buffer
    return -1;
}
```

### Validation Flow

```
Input → Validator Check → if Invalid: Print Error, Return false
                         → if Valid: Proceed with operation
```

### Error Messages Categories

1. **Input Errors**: "ISBN must be exactly 13 digits"
2. **Logic Errors**: "Book already exists"
3. **File Errors**: "Error reading file: [message]"
4. **Operation Errors**: "Book already borrowed"

---

## Constants & Configuration

```java
// Book.java
private static final long serialVersionUID = 1L;

// Validator.java
private static final int MIN_YEAR = 1000;
private static final int MAX_YEAR = 2025;
private static final int ISBN_LENGTH = 13;

// FileHandler.java
private static final String BOOKS_FILE = "books.txt";
private static final String DELIMITER = "|";

// Library.java
private static final String SEPARATOR = "═══...";

// Main.java
private static final String MENU_SEPARATOR = "═══...";
```

---

## Future Extension Points

### 1. Database Integration
```java
// Replace FileHandler.loadBooks() with:
// public static ArrayList<Book> loadBooksFromDatabase() {}
```

### 2. User Authentication
```java
// Add before menu loop:
// User user = authenticateUser();
// library.setCurrentUser(user);
```

### 3. Book Reservations
```java
// Add to Book class:
// private Queue<String> reservations;
// Add to Library:
// public boolean reserveBook(String isbn, String userId) {}
```

### 4. Due Dates
```java
// Add to Book class:
// private LocalDate dueDate;
// Add to Library:
// public boolean borrowBook(String isbn, int daysLimit) {}
```

### 5. Reporting
```java
// Add to Library:
// public void generateReport(ReportType type) {}
// public int getOverdueBooks() {}
```

---

## Performance Characteristics

### Time Complexity

| Operation | Complexity | Notes |
|-----------|-----------|-------|
| Add Book | O(n) | Linear search for duplicate check |
| Remove Book | O(n) | Linear search + removal |
| Search | O(n) | Full list scan |
| View All | O(n) | Display all books |
| Borrow/Return | O(n) | Find + update |

### Space Complexity

| Storage | Complexity | Notes |
|---------|-----------|-------|
| Library | O(n) | ArrayList stores n books |
| File | O(n) | Line per book in books.txt |

### Optimization Opportunities

1. **HashMap<ISBN, Book>** for O(1) ISBN lookup
2. **TreeSet** for sorted searches
3. **Database indexing** for large libraries
4. **Partial text indexing** for full-text search

---

## Security Considerations

### Current System

1. **Input Validation**
   - ISBN format validation
   - Year range validation
   - Empty string checks

2. **File Permissions**
   - Assumes local file system access
   - No authentication/authorization

3. **Data Integrity**
   - Atomic file writes (complete or fail)
   - No corruption handling

### Future Improvements

1. Add user authentication
2. Implement access control (admin/librarian/patron)
3. Database encryption for stored data
4. Audit logging for operations
5. Data backup mechanisms
6. SQL injection prevention (if using database)

---

## Testing Strategy

### Unit Tests (Recommended)

```java
// Test Validator
testValidISBN()
testInvalidISBN()
testValidYear()
testInvalidYear()

// Test Book
testBookCreation()
testBookToString()

// Test Library
testAddBook()
testDuplicateISBNPrevention()
testSearch()
testBorrowAvailability()

// Test FileHandler
testLoadBooks()
testSaveBooks()
testFileCreation()
```

### Integration Tests

```java
// Add book → Save → Load → Verify
testAddAndPersist()

// Add → Borrow → Save → Load → Verify status
testBorrowAndPersist()

// Search consistency across operations
testSearchAfterModifications()
```

### Manual Testing Scenarios

Refer to QUICKSTART.md for test cases.

---

## Code Quality Metrics

### Code Coverage

- **Classes**: 5 (100% included)
- **Methods**: ~40 public methods
- **Lines**: ~1500 lines of code
- **Documentation**: Javadoc for all public members

### Code Standards

✓ Java Naming Conventions  
✓ Proper encapsulation (private/public)  
✓ DRY principle (no code duplication)  
✓ SOLID principles applied  
✓ Consistent formatting  
✓ Meaningful variable names  
✓ Proper use of Collections  
✓ Exception handling  

---

## Version History

| Version | Date | Changes |
|---------|------|---------|
| 1.0 | Apr 2026 | Initial release |

---

## References

- **Java Documentation**: https://docs.oracle.com/javase/
- **Collections Framework**: ArrayList, Scanner
- **I/O Streams**: BufferedReader, BufferedWriter
- **Best Practices**: Code conventions, error handling

---

**For Questions**: Refer to inline Javadoc comments in each class.
