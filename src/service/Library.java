package service;

import model.Book;
import model.Member;
import storage.FileManager;

import java.util.ArrayList;

public class Library {
    private Integer curID = 1;

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    String storageIDPath = "src/resources/StorageID.txt";
    String storageBooksPath = "src/resources/StorageBooks.txt";
    String storageMembersPath = "src/resources/StorageMembers.txt";

    public boolean addBook(String title, String author, int year) {
        if (title.contains(";") || author.contains(";"))
            return false;

        books.add(new Book(curID++, title, true, year, author));

        FileManager.Save.saveAll(this, storageIDPath, storageBooksPath, storageMembersPath);

        return true;
    }

    public Book findBookById(int id) {
        for (Book book : books)
            if (book.getId() == id)
                return book;

        return null;
    }

    public ArrayList<Book> findBookByTitle(String title) {
        ArrayList<Book> booksFound = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().contains(title)) {
                booksFound.add(book);
            }
        }

        return booksFound;
    }

    public boolean removeBookByID(int id) {
        Book bookToRemove = findBookById(id);

        if (bookToRemove == null || !bookToRemove.isAvailable())
            return false;

        books.remove(bookToRemove);

        FileManager.Save.saveAll(this, storageIDPath, storageBooksPath, storageMembersPath);

        return true;
    }

    public boolean signUp(String name, String email, String password) {
        boolean isAdmin = password.equals("a1m2i3n4");

        boolean canAdd = true;

        for (Member member : getMembers()) {
            if (member.getEmail().equals(email)) {
                canAdd = false;
                break;
            }
        }

        if (name.contains(";") || email.contains(";") || password.contains(";"))
            canAdd = false;

        if (!canAdd)
            return false;

        members.add(new Member(curID++, name, email, password, isAdmin));

        FileManager.Save.saveAll(this, storageIDPath, storageBooksPath, storageMembersPath);

        return true;
    }

    public Member logIn(String email, String password) {
        Member member = findMemberByEmail(email);

        if (member == null)
            return null;

        if (password.equals(member.getPassword()))
            return member;

        return null;
    }

    public Member findMemberById(int id) {
        for (Member member : members)
            if (member.getId() == id)
                return member;

        return null;
    }

    public Member findMemberByEmail(String email) {
        for (Member member : members)
            if (member.getEmail().equals(email))
                return member;

        return null;
    }

    public boolean isBookAvailable(int id) {
        Book book = findBookById(id);

        return book != null && book.isAvailable();
    }

    public boolean borrowBook(int memberId, int bookId) {
        if (!isBookAvailable(bookId))
            return false;

        Book book = findBookById(bookId);
        Member member = findMemberById(memberId);

        if (member == null || book == null)
            return false;

        if (member.borrowedBooks.size() >= Member.MAX_BOOKS)
            return false;

        member.borrowedBooks.add(book);

        book.setAvailable(false);

        FileManager.Save.saveAll(this, storageIDPath, storageBooksPath, storageMembersPath);

        return true;
    }

    public boolean returnBook(int memberId, int bookId) {
        Book book = findBookById(bookId);
        Member member = findMemberById(memberId);

        if (member == null || book == null)
            return false;

        boolean found = false;

        for (Book book1 : member.borrowedBooks) {
            if (book1.getId() == bookId) {
                member.borrowedBooks.remove(book1);
                found = true;
                break;
            }
        }

        if (!found)
            return false;

        book.setAvailable(true);

        FileManager.Save.saveAll(this, storageIDPath, storageBooksPath, storageMembersPath);

        return true;
    }

    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }

    public void setMembers(ArrayList<Member> members) {
        this.members = members;
    }

    public Integer getCurID() {
        return curID;
    }

    public void setCurID(Integer curID) {
        this.curID = curID;
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public ArrayList<Member> getMembers() {
        return members;
    }
}
