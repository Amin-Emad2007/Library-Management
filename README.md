# Library Management System :-

A console application written in plain Java that manages a small library: books, members, borrowing and returning. Data is saved to text files, so nothing is lost when you close the program.

I built this as my first Java project after learning OOP and file I/O. My background is C++ and competitive programming, and this project was my way of learning how to structure a real program instead of a single-file solution.

## Features

- **Accounts:** sign up and log in with an email and password
- **Two roles:** regular members and admins
- **Books:** show all books, search by title, add and remove books (admin only)
- **Borrowing:** borrow and return books by ID, with a limit of 3 books per member
- **Safety rules:** a borrowed book cannot be removed, and an unavailable book cannot be borrowed
- **Members:** admins can list all registered members
- **Persistence:** books, members and the ID counter are saved to files after every change

## Menus

**Start menu**

```
1. Log in
2. Sign up
3. Exit
```

**After login**

```
0. Show Members          (admin only)
1. Show books
2. Borrow a book by ID
3. Return a book by ID
4. Show borrowed books
5. Search for a book by title
6. Add book              (admin only)
7. Remove a book         (admin only)
8. Log out
```

## Project structure

```
.
├── src/
│   ├── Main.java              # loads data, starts the menu, saves on exit
│   ├── model/
│   │   ├── Item.java          # abstract parent of anything the library owns
│   │   ├── Book.java          # extends Item
│   │   ├── Person.java        # abstract parent of people
│   │   └── Member.java        # extends Person, holds borrowed books
│   ├── service/
│   │   └── Library.java       # business logic: add, remove, borrow, return, sign up
│   ├── storage/
│   │   ├── Storable.java      # interface: toFileString()
│   │   └── FileManager.java   # reads and writes the data files
│   ├── ui/
│   │   └── Menu.java          # console input and output
│   └── resources/
│       ├── StorageBooks.txt
│       ├── StorageMembers.txt
│       └── StorageID.txt
└── README.md
```

## How to run

You need a JDK (Java 17 or newer is recommended). Run these commands **from the project root**, because the data files are read from `src/resources/` using relative paths.

**Compile**

```bash
javac -d out src/Main.java src/model/*.java src/service/*.java src/storage/*.java src/ui/*.java
```

**Run**

```bash
java -cp out Main
```

Or open the folder in IntelliJ IDEA, mark `src` as the sources root, and run `Main`. Make sure the working directory is the project root.

## Data format

Each record uses a header line, then fields separated by `;`.

**Books** (`StorageBooks.txt`)

```
book 5
<id>;<title>;<available>;<year>;<author>
```

**Members** (`StorageMembers.txt`)

```
member 5
<id>;<name>;<email>;<password>;<isAdmin>
<number of borrowed books>
<borrowed book id>
...
```

Members store only the IDs of their borrowed books. On startup these IDs are linked to the real `Book` objects, so there is a single copy of each book in memory.

## Concepts used

| Concept | Where |
|---|---|
| Inheritance | `Book extends Item`, `Member extends Person` |
| Abstraction | `Item` and `Person` are abstract classes |
| Interface | `Storable` |
| Encapsulation | private fields with getters and setters |
| Collections | `ArrayList` for books, members and borrowed books |
| File I/O | `BufferedReader`, `BufferedWriter`, try-with-resources |
| Static and final | `Member.MAX_BOOKS`, the shared ID counter |
| Layered design | model, service, storage, ui |

## Known limitations

I know about these and plan to fix them. Being honest about them is part of the project.

- Passwords are stored in plain text in `StorageMembers.txt`. This is acceptable for a learning project and **not** for real software. They should be hashed.
- The admin sign-up password is hardcoded in `Library.signUp`.
- A `;` inside a title, name or email will corrupt the data files.
- Entering text where a number is expected closes the program instead of asking again.
- Custom exceptions are not used. Operations return `true` or `false`, so some error messages are less specific than they should be.
- Search matches the title only, and is case-sensitive.
- `Menu.start()` is very long and should be split into smaller methods.
- `FileManager` and `Library` depend on each other, which should be separated.

## What I learned

- Separating code into packages makes each class easier to reason about.
- A program that works on valid input is not the same as a robust one. Bad input and broken files need to be handled on purpose.
- Linking objects by ID instead of copying them avoids data going out of sync.
- A code review caught real bugs that I did not notice myself, including one that let a borrowed book be removed.

## Possible next steps

- Hash passwords and remove the hardcoded admin password
- Add custom exceptions and a safe `readInt()` helper
- Search by author, case-insensitive
- Due dates with `LocalDate` and late fees
- Move storage to a database with JDBC
- Unit tests with JUnit

## Author

Amin, 2nd-year Computer Science student, University of Jordan.
