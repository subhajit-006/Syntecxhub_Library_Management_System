# Quick Start Guide

## 30-Second Startup

### On Windows:
```
1. Open Command Prompt (cmd)
2. Navigate to: cd "Library Management System"
3. Type: run.bat
4. Press Enter
```

That's it! The application will compile and run automatically.

---

## Alternative Methods

### Method 1: Compile Only (Windows)
```
compile.bat
cd bin
java com.library.Main
```

### Method 2: Manual Compilation (All OS)
```
mkdir bin
javac -d bin src/com/library/*.java
cd bin
java com.library.Main
```

### Method 3: Maven (If installed)
```
mvn clean compile
mvn exec:java -Dexec.mainClass="com.library.Main"
```

---

## First-Time Setup

1. **Extract/Download** the project folder
2. **Open terminal/command prompt**
3. **Navigate to project directory**
4. **Run: `run.bat`** (Windows) or `javac -d bin src/com/library/*.java` (Other OS)
5. **Start using!**

---

## What Happens First Run?

When you run the application for the first time:
- `books.txt` is automatically created
- Library is empty (shows 0 total books)
- You can immediately start adding books

---

## Basic Operations

### Add a Book (Option 1)
```
Title: The Great Gatsby
Author: F. Scott Fitzgerald
Genre: Fiction
Year: 1925
ISBN: 9780743273565  ← must be exactly 13 digits
```

### Search (Option 3)
- By Title: "Great"
- By Author: "Fitzgerald"
- By Genre: "Fiction"

### Borrow Book (Option 6)
```
Enter ISBN: 9780743273565
Status changes: Available → Borrowed
```

### View All Books (Option 4)
Shows table with all books and their status

---

## Preventing Common Errors

❌ **DON'T**: Enter ISBN with letters  
✓ **DO**: Use exactly 13 numbers: 9780743273565

❌ **DON'T**: Enter year as 202X (future)  
✓ **DO**: Use year between 1000-2025

❌ **DON'T**: Leave title/author blank  
✓ **DO**: Enter actual book information

❌ **DON'T**: Try same ISBN twice  
✓ **DO**: Each ISBN must be unique

---

## File Structure After First Run

```
Library Management System/
├── src/                    ← Source files
├── bin/                    ← Compiled classes (auto-created)
├── books.txt               ← Your data (auto-created)
├── run.bat                 ← Use this
├── compile.bat             ← Or this
├── pom.xml                 ← Maven optional
└── README.md               ← Full documentation
```

---

## Need Help?

| Problem | Solution |
|---------|----------|
| "javac not found" | Install Java JDK, add to PATH |
| Books don't save | Check write permissions in directory |
| ISBN error | Must be exactly 13 digits, numbers only |
| Year error | Must be between 1000 and 2025 |
| Can't run .bat | Use manual javac command instead |

---

## Sample Data to Try

Add these books to test:

1. **The Great Gatsby**
   - Author: F. Scott Fitzgerald
   - Genre: Classic Fiction
   - Year: 1925
   - ISBN: 9780743273565

2. **To Kill a Mockingbird**
   - Author: Harper Lee
   - Genre: Classic Fiction
   - Year: 1960
   - ISBN: 9780061120084

3. **1984**
   - Author: George Orwell
   - Genre: Dystopian Fiction
   - Year: 1949
   - ISBN: 9780451524935

4. **The Catcher in the Rye**
   - Author: J.D. Salinger
   - Genre: Fiction
   - Year: 1951
   - ISBN: 9780316769174

After adding, try:
- Searching by author
- Borrowing a book
- Viewing all books
- Searching again to confirm borrow status

---

## Full Feature List

1. ✓ Add Book with validation
2. ✓ Remove Book with confirmation
3. ✓ Search by Title/Author/Genre
4. ✓ View All Books formatted table
5. ✓ Update Book details
6. ✓ Borrow/Return Book
7. ✓ Exit application
8. ✓ Automatic file saving
9. ✓ Error handling
10. ✓ ISBN validation
11. ✓ Year validation
12. ✓ Duplicate prevention
13. ✓ Statistics display

---

## Menu Shortcuts

```
Menu shows:
1 = Add Book
2 = Remove Book
3 = Search Book
4 = View All Books
5 = Update Book
6 = Borrow/Return
7 = Exit

Just type the number and press Enter!
```

---

**Ready to go!** Run `run.bat` now and start managing your library! 📚
