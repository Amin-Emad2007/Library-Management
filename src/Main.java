import service.Library;
import storage.FileManager;
import ui.Menu;

import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        String storageIDPath = "src/resources/StorageID.txt";
        String storageBooksPath = "src/resources/StorageBooks.txt";
        String storageMembersPath = "src/resources/StorageMembers.txt";

        Library library = new Library();

        FileManager.Load.loadAll(library, storageIDPath, storageBooksPath, storageMembersPath);

        try {
            new Menu(library).start();
        }

        catch (Exception e) {
            System.out.println("You must enter a number from a list");
        }

        FileManager.Save.saveAll(library, storageIDPath, storageBooksPath, storageMembersPath);
    }
}

/*
 * ====================================================================
 *  CODE REVIEW - Library System (Project 1)
 *  Overall: 6.5 / 10 - it works and is a solid first project,
 *  but it has real bugs and design problems to fix before Project 2.
 * ====================================================================
 *
 * WHAT YOU DID WELL
 *  - Clean package split: model / service / storage / ui.
 *  - try-with-resources for files, and a missing file is handled.
 *  - You went beyond the spec: login, sign-up, admin vs member.
 *  - Saving after every change means a crash does not lose data.
 *  - Good use of static final (MAX_BOOKS), inheritance, an interface.
 *
 * FIX FIRST (real bugs)
 *  (Done) 1. Removing a borrowed book: Library.removeBookByID never checks
 *     if the book is borrowed. The member keeps a copy, returnBook()
 *     can no longer find the book, and the slot is stuck forever.
 *     -> Refuse to remove a book that is not available.
 *
 *  (Done) 2. Borrowed books are COPIES after a restart: loadMembers() does
 *     "new Book(bookInfo)" instead of using the Book object that is in
 *     library.books. Two objects for the same book will go out of sync.
 *     -> Save only the borrowed book IDs in the members file, then after
 *        loading both lists, link them with findBookById().
 *
 *  (Done) 3. Any wrong input ends the program: InputMismatchException is
 *     caught only in Main around the whole menu, so typing a letter
 *     closes the app. -> Write a readInt() helper in Menu that reads
 *     with nextLine() + Integer.parseInt() inside a try/catch loop and
 *     asks again. Use it for every number input.
 *
 *  4. Loading is fragile:
 *     - loadBooks/loadMembers use "else break": one unexpected line
 *       silently stops loading everything after it.
 *     - A bad number throws NumberFormatException (not IOException),
 *       which is not caught, so the program crashes at startup.
 *     - A ';' inside a title or name corrupts the file.
 *     - If StorageID.txt is missing, loadID returns 0 and IDs restart
 *       and collide with existing ones.
 *     -> Wrap each record in try/catch and skip bad ones. Compute
 *        curID as (max id found) + 1 instead of trusting a file.
 *        Reject or replace ';' on input.
 *
 *  5. Security:
 *     - The admin password "a1m2i3n4" is hardcoded in Library.signUp,
 *       so anyone who reads the source or the data file is an admin.
 *     - Passwords are stored in plain text AND printed in
 *       "Show Members" (Menu, case 0). Never print passwords.
 *     -> Hash passwords (SHA-256 + salt for practice, BCrypt in real
 *        projects). Make the first registered user the admin, or set
 *        the admin by hand in the data file.
 *
 * IMPROVE THE DESIGN
 *  6. Custom exceptions are missing (they were in the spec).
 *     borrowBook() returns false, so the menu prints "The book is not
 *     available" even when the book does not exist or the member
 *     already has 3 books. returnBook() says "not in our library" when
 *     the member just did not borrow that book.
 *     -> Throw BookNotFoundException, BookNotAvailableException,
 *        BorrowLimitException... and print e.getMessage() in Menu.
 *
 *  7. Item and Person are abstract but have no abstract methods
 *     (getDetails() / getRole() were planned), so abstraction is not
 *     really used. Storable exists, but FileManager never uses it
 *     polymorphically. -> Add the abstract methods and let FileManager
 *     work with Storable.
 *
 *  8. Encapsulation: Member.borrowedBooks is public and Library edits
 *     it directly, skipping Member.borrowBook() (which silently ignores
 *     the book when the member is full). -> Make the field private and
 *     add borrowBook, returnBook, canBorrow and an unmodifiable
 *     getBorrowedBooks().
 *
 *  9. Menu.start() is about 250 lines and 4 levels deep, with a labeled
 *     block. -> Split into guestMenu(), memberMenu(member),
 *     handleBorrow(), handleReturn()... and write ONE printBook(Book)
 *     method (the same printf appears 4 times). Rules like "has no
 *     borrowed books" belong in Library/Member, not in Menu.
 *
 * 10. Layering: Library calls FileManager itself and keeps its own copy
 *     of the file paths (Main has the same paths again). The service
 *     class should only contain logic. -> Main or Menu decides when to
 *     save. Keep the paths in one place (constants).
 *     "src/resources/..." only works when you run from the project
 *     root, so use a separate "data/" folder instead.
 *
 * 11. Book(String[]) and Member(String[]) put the file format inside the
 *     model classes. Move parsing into FileManager. The "book 5" header
 *     line is never validated, so drop it and use one line per record:
 *       book:    id;title;available;year;author
 *       member:  id;name;email;passwordHash;isAdmin;borrowedId1,borrowedId2
 *
 * SMALL THINGS
 *  - Search is case-sensitive and title-only. Use toLowerCase() and
 *    add search by author.
 *  - No validation: empty title/name/email, negative year, bad email
 *    format. Emails should be compared ignoring case.
 *  - Non-admins see options 6 and 7 in the menu. Hide them.
 *  - "Show books" and "Show members" print nothing when the list is
 *    empty. Print "No books found" instead.
 *  - Menu case 0: the printf has no \n at the end, so the dashes appear
 *    on the same line as "Is admin".
 *  - Unused import java.sql.SQLOutput. Integer curID should be int.
 *    getIsAdmin() is better named isAdmin(). The main parameter is
 *    named "arg", so use "args".
 *  - Add equals() and hashCode() to Book and Member.
 *
 * SUGGESTED ORDER
 *  1) bugs 1 and 2
 *  2) readInt()
 *  3) exceptions
 *  4) split Menu
 *  5) loading robustness
 *  6) passwords
 *  7) the rest.
 *  After 6 and 10, Library no longer touches files, so you can write
 *  JUnit tests for it. That is a great next skill.
 */