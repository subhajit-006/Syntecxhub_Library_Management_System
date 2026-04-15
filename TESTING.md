# Testing Guide - Library Management System

## Overview

This guide provides comprehensive testing scenarios for the Library Management System. Follow these tests to ensure the application works correctly.

---

## Pre-Test Setup

1. **Clean Start**: Delete `books.txt` if it exists
2. **Compile**: Run `compile.bat` (or `compile.sh` on Unix)
3. **Run**: Navigate to bin folder and run `java com.library.Main`

---

## Test Suite 1: Basic Operations

### Test 1.1 - Add Books

**Steps**:
1. Select option "1. Add Book"
2. Enter the following book:
   - Title: `The Great Gatsby`
   - Author: `F. Scott Fitzgerald`
   - Genre: `Fiction`
   - Year: `1925`
   - ISBN: `9780743273565`

**Expected Result**:
```
✓ Book added successfully!
```

**Result**: ✓ Pass / ✗ Fail

---

### Test 1.2 - View All Books

**Steps**:
1. Add at least 2 books (use Test 1.1 as reference)
2. Select option "4. View All Books"

**Expected Result**:
- Table displays with headers: Title, Author, Genre, Year, ISBN, Status
- All added books appear in the table
- Each book shows as "Available"

**Sample Output**:
```
═══════════════════════════════════════════════════════════════════════
                    ALL BOOKS IN LIBRARY
═══════════════════════════════════════════════════════════════════════
Title                          | Author                    | Genre
The Great Gatsby               | F. Scott Fitzgerald       | Fiction
The Catcher in the Rye         | J.D. Salinger             | Fiction
═══════════════════════════════════════════════════════════════════════
Total books: 2
```

**Result**: ✓ Pass / ✗ Fail

---

### Test 1.3 - Remove Book

**Data Needed**: At least 1 book in library

**Steps**:
1. Note the ISBN of a book (or use: `9780743273565`)
2. Select option "2. Remove Book"
3. Enter the ISBN
4. Confirm with "y"

**Expected Result**:
```
✓ Book removed successfully!
```

**Verification**: Run "4. View All Books" and confirm book is gone

**Result**: ✓ Pass / ✗ Fail

---

## Test Suite 2: Validation Tests

### Test 2.1 - ISBN Validation

**Test Case A**: ISBN too short
```
ISBN: 978074327356  (12 digits instead of 13)
Expected: ✗ Error: ISBN must be exactly 13 digits. You entered: 12 digits.
```

**Test Case B**: ISBN too long
```
ISBN: 97807432735650  (14 digits instead of 13)
Expected: ✗ Error: ISBN must be exactly 13 digits. You entered: 14 digits.
```

**Test Case C**: ISBN contains letters
```
ISBN: 978074327356X
Expected: ✗ Error: ISBN must contain only numeric digits.
```

**Test Case D**: ISBN empty
```
ISBN: (press Enter without typing)
Expected: ✗ Error: ISBN cannot be empty.
```

**Results**:
- Test A: ✓ Pass / ✗ Fail
- Test B: ✓ Pass / ✗ Fail
- Test C: ✓ Pass / ✗ Fail
- Test D: ✓ Pass / ✗ Fail

---

### Test 2.2 - Year Validation

**Test Case A**: Year too old
```
Year: 999
Expected: ✗ Error: Year must be between 1000 and 2025. You entered: 999
```

**Test Case B**: Year too far future
```
Year: 2026
Expected: ✗ Error: Year must be between 1000 and 2025. You entered: 2026
```

**Test Case C**: Valid year (boundary)
```
Year: 1000 (or 2025)
Expected: ✓ Accepts and continues
```

**Results**:
- Test A: ✓ Pass / ✗ Fail
- Test B: ✓ Pass / ✗ Fail
- Test C: ✓ Pass / ✗ Fail

---

### Test 2.3 - Empty Field Validation

**Steps**:
1. Select "1. Add Book"
2. Leave title empty (press Enter immediately)

**Expected Result**:
```
✗ Error: Title cannot be empty.
```

**Repeat for**:
- Author field
- Genre field

**Results**:
- Title: ✓ Pass / ✗ Fail
- Author: ✓ Pass / ✗ Fail
- Genre: ✓ Pass / ✗ Fail

---

### Test 2.4 - Duplicate ISBN Prevention

**Steps**:
1. Add book with ISBN: `9780743273565`
2. Try adding another book with same ISBN: `9780743273565`

**Expected Result**:
```
✗ Error: A book with ISBN 9780743273565 already exists.
```

**Result**: ✓ Pass / ✗ Fail

---

## Test Suite 3: Search Functionality

### Test 3.1 - Search by Title

**Setup**: Add these books:
```
1. The Great Gatsby
2. The Catcher in the Rye
3. 1984
```

**Test Case A**: Partial match
```
Search term: "The"
Expected: Returns books 1 and 2 (both start with "The")
```

**Test Case B**: Case insensitive
```
Search term: "great"
Expected: Returns "The Great Gatsby"
```

**Test Case C**: No matches
```
Search term: "Harry Potter"
Expected: ✗ No books found for Title search.
```

**Results**:
- Case A: ✓ Pass / ✗ Fail
- Case B: ✓ Pass / ✗ Fail
- Case C: ✓ Pass / ✗ Fail

---

### Test 3.2 - Search by Author

**Test Case A**: Partial match
```
Search term: "Scott"
Expected: Returns "The Great Gatsby" (F. Scott Fitzgerald)
```

**Test Case B**: Full name
```
Search term: "F. Scott Fitzgerald"
Expected: Returns "The Great Gatsby"
```

**Results**:
- Case A: ✓ Pass / ✗ Fail
- Case B: ✓ Pass / ✗ Fail

---

### Test 3.3 - Search by Genre

**Test Case A**: Exact genre
```
Search term: "Fiction"
Expected: Returns all books with "Fiction" genre
```

**Test Case B**: Partial match
```
Search term: "Fic"
Expected: Returns all books with "Fiction" (substring match)
```

**Results**:
- Case A: ✓ Pass / ✗ Fail
- Case B: ✓ Pass / ✗ Fail

---

## Test Suite 4: Borrow & Return

### Test 4.1 - Borrow Book

**Setup**: Add a book with ISBN `9780743273565`

**Steps**:
1. Select "6. Borrow / Return Book"
2. Select "1. Borrow a Book"
3. Enter ISBN: `9780743273565`

**Expected Result**:
```
✓ Book borrowed successfully! Please return it soon.
```

**Verification**:
- Run "4. View All Books"
- Confirm book status shows "Borrowed" (not "Available")

**Result**: ✓ Pass / ✗ Fail

---

### Test 4.2 - Cannot Borrow Already Borrowed Book

**Setup**: Complete Test 4.1 first

**Steps**:
1. Try to borrow same book again (ISBN: `9780743273565`)

**Expected Result**:
```
✗ Error: This book is already borrowed by someone.
```

**Result**: ✓ Pass / ✗ Fail

---

### Test 4.3 - Return Book

**Setup**: Complete Test 4.1 first (book is borrowed)

**Steps**:
1. Select "6. Borrow / Return Book"
2. Select "2. Return a Book"
3. Enter ISBN: `9780743273565`

**Expected Result**:
```
✓ Book returned successfully! Thank you.
```

**Verification**:
- Run "4. View All Books"
- Confirm book status shows "Available" again

**Result**: ✓ Pass / ✗ Fail

---

### Test 4.4 - Cannot Return Already Available Book

**Setup**: Have an available book

**Steps**:
1. Try to return an available book

**Expected Result**:
```
✗ Error: This book is already available in the library.
```

**Result**: ✓ Pass / ✗ Fail

---

## Test Suite 5: Update Book

### Test 5.1 - Update Single Field

**Setup**: Add a book with ISBN `9780743273565`

**Steps**:
1. Select "5. Update Book"
2. Enter ISBN: `9780743273565`
3. New title: (press Enter to skip)
4. New author: `Updated Author Name`
5. New genre: (press Enter to skip)

**Expected Result**:
```
✓ Book updated successfully!
```

**Verification**:
- Run "4. View All Books"
- Author field should show "Updated Author Name"
- Other fields unchanged

**Result**: ✓ Pass / ✗ Fail

---

### Test 5.2 - Update Multiple Fields

**Setup**: Add a book with ISBN `9780743273565`

**Steps**:
1. Select "5. Update Book"
2. Enter ISBN: `9780743273565`
3. New title: `New Title`
4. New author: `New Author`
5. New genre: `New Genre`

**Expected Result**:
```
✓ Book updated successfully!
```

**Verification**: All three fields updated in view

**Result**: ✓ Pass / ✗ Fail

---

### Test 5.3 - Update Nonexistent Book

**Steps**:
1. Select "5. Update Book"
2. Enter ISBN: `1234567890123` (non-existent)

**Expected Result**:
```
✗ Error: No book found with ISBN 1234567890123
```

**Result**: ✓ Pass / ✗ Fail

---

## Test Suite 6: Data Persistence

### Test 6.1 - Data Persists After Exit

**Steps**:
1. Add 3 books to library
2. Select "7. Exit"
3. Restart application
4. Select "4. View All Books"

**Expected Result**:
- All 3 previously added books are still in library
- books.txt file exists in project root

**Verification**:
- Open `books.txt` in text editor
- Should contain 3 lines of book data

**Result**: ✓ Pass / ✗ Fail

---

### Test 6.2 - Borrow Status Persists

**Steps**:
1. Add a book
2. Borrow the book
3. Exit application
4. Restart application
5. Select "4. View All Books"

**Expected Result**:
- Book shows status as "Borrowed" (not "Available")

**Verification**: Check `books.txt` - last field should be `false` for that book

**Result**: ✓ Pass / ✗ Fail

---

### Test 6.3 - Remove Persists After Restart

**Steps**:
1. Add a book
2. Remove the book
3. Exit application
4. Restart application
5. Select "4. View All Books"

**Expected Result**:
- Book is no longer in library
- books.txt doesn't contain that book

**Result**: ✓ Pass / ✗ Fail

---

## Test Suite 7: Edge Cases

### Test 7.1 - Empty Library Operation

**Setup**: Ensure no books in library (delete books.txt or start fresh)

**Test Case A**: View All Books
```
Expected: ✗ Library is empty. No books to display.
```

**Test Case B**: Search for book
```
Expected: ✗ No books found for [search type] search.
```

**Test Case C**: Remove book
```
Enter ISBN: 9780743273565
Expected: ✗ Error: No book found with ISBN 9780743273565
```

**Results**:
- Case A: ✓ Pass / ✗ Fail
- Case B: ✓ Pass / ✗ Fail
- Case C: ✓ Pass / ✗ Fail

---

### Test 7.2 - Invalid Menu Choice

**Steps**:
1. At main menu, enter: `8`

**Expected Result**:
```
✗ Invalid choice. Please enter a number between 1 and 7.
```

**Verification**: Menu reappears

**Result**: ✓ Pass / ✗ Fail

---

### Test 7.3 - Non-numeric Input

**Steps**:
1. At main menu, enter: `abc`

**Expected Result**:
```
✗ Invalid choice. Please enter a number between 1 and 7.
```

**Verification**: Menu reappears

**Result**: ✓ Pass / ✗ Fail

---

### Test 7.4 - Confirmation Cancel (Delete)

**Setup**: Add a book with ISBN `9780743273565`

**Steps**:
1. Select "2. Remove Book"
2. Enter ISBN: `9780743273565`
3. Type: `n` (instead of y)

**Expected Result**:
```
✓ Operation cancelled.
```

**Verification**: Book still exists in library

**Result**: ✓ Pass / ✗ Fail

---

## Test Suite 8: Library Statistics

### Test 8.1 - Statistics Display

**Setup**: Add 3 books total, borrow 1 book

**Steps**:
1. Run application
2. Check statistics at startup

**Expected Output**:
```
Total Books:     3
Available:       2
Borrowed:        1
```

**Verification**: Math checks out (3 total, 2 available, 1 borrowed)

**Result**: ✓ Pass / ✗ Fail

---

## Test Suite 9: Removal Confirmation

### Test 9.1 - Confirm Before Delete

**Steps**:
1. Select "2. Remove Book"
2. At "Are you sure? (y/n):" prompt, enter: `y`
3. Confirm book is deleted

**Expected Result**: Book is removed

**Test A**: ✓ Pass / ✗ Fail

---

### Test 9.2 - Cancel Deletion

**Steps**:
1. Select "2. Remove Book"
2. At "Are you sure? (y/n):" prompt, enter: `n`

**Expected Result**: Book is not deleted, menu returns

**Test B**: ✓ Pass / ✗ Fail

---

## Test Summary Template

```
═══════════════════════════════════════════════════════
           LIBRARY MANAGEMENT SYSTEM
                TEST RESULTS
═══════════════════════════════════════════════════════

DATE: ____________
TESTER: ____________
VERSION: 1.0

SUITE 1: Basic Operations
├─ Test 1.1 (Add Books): ✓ / ✗
├─ Test 1.2 (View All): ✓ / ✗
└─ Test 1.3 (Remove): ✓ / ✗

SUITE 2: Validation
├─ Test 2.1 (ISBN): ✓ / ✗
├─ Test 2.2 (Year): ✓ / ✗
├─ Test 2.3 (Empty): ✓ / ✗
└─ Test 2.4 (Duplicate): ✓ / ✗

SUITE 3: Search
├─ Test 3.1 (Title): ✓ / ✗
├─ Test 3.2 (Author): ✓ / ✗
└─ Test 3.3 (Genre): ✓ / ✗

SUITE 4: Borrow/Return
├─ Test 4.1 (Borrow): ✓ / ✗
├─ Test 4.2 (Already Borrowed): ✓ / ✗
├─ Test 4.3 (Return): ✓ / ✗
└─ Test 4.4 (Already Available): ✓ / ✗

SUITE 5: Update
├─ Test 5.1 (Single Field): ✓ / ✗
├─ Test 5.2 (Multiple): ✓ / ✗
└─ Test 5.3 (Not Found): ✓ / ✗

SUITE 6: Persistence
├─ Test 6.1 (Survives Exit): ✓ / ✗
├─ Test 6.2 (Borrow Status): ✓ / ✗
└─ Test 6.3 (Remove Persists): ✓ / ✗

SUITE 7: Edge Cases
├─ Test 7.1 (Empty Library): ✓ / ✗
├─ Test 7.2 (Invalid Menu): ✓ / ✗
├─ Test 7.3 (Non-numeric): ✓ / ✗
└─ Test 7.4 (Cancel Confirm): ✓ / ✗

SUITE 8: Statistics
└─ Test 8.1 (Display): ✓ / ✗

SUITE 9: Removal
├─ Test 9.1 (Confirm Yes): ✓ / ✗
└─ Test 9.2 (Confirm No): ✓ / ✗

═══════════════════════════════════════════════════════
TOTAL PASSED: _____ / 30
TOTAL FAILED: _____ / 30
SUCCESS RATE: _____%

NOTES:
[Any issues found or special observations]
```

---

## Troubleshooting Test Failures

| Symptom | Likely Cause | Solution |
|---------|--------------|----------|
| No output after compile | Classpath issue | Ensure `bin` directory exists and has compiled classes |
| Books not saving | Directory permissions | Run from writable directory |
| Validation not working | Logic error | Check Validator.java implementation |
| Search returns empty | Case sensitivity | Search is case-insensitive, verify data |
| ISBN error on valid input | Format issue | ISBN must be exactly 13 numeric digits only |
| File not found | Wrong directory | Run from project root `bin` subdirectory |

---

## Performance Testing

### Test Data Sets

**Small Set** (10 books):
```
Expected response time: < 100ms for any operation
```

**Medium Set** (100 books):
```
Expected response time: < 500ms for searches
```

**Large Set** (1000 books):
```
Expected response time: < 2 seconds for searches
```

---

**Happy Testing! 📚✓**
