package model;

import storage.Storable;

import java.util.ArrayList;

public class Member extends Person implements Storable {
    public static final int MAX_BOOKS = 3;
    public ArrayList<Book> borrowedBooks = new ArrayList<>();

    public void borrowBook(Book book){
        if (borrowedBooks.size() == MAX_BOOKS)
            return;

        borrowedBooks.add(book);
    }

    public Member(int id, String name, String email, String password, boolean isAdmin) {
        super(id, name, email, password, isAdmin);
    }

    public Member(String[] info) {
        super(Integer.parseInt(info[0]),info[1],info[2],info[3],Boolean.parseBoolean(info[4]));
    }

    public int numberOfBorrowedBooks() {
        return borrowedBooks.size();
    }

    @Override
    public String toFileString() {

        StringBuilder str = new StringBuilder("member 5\n" + getId() + ';' + getName() + ';' + getEmail() + ';' + getPassword() + ';' + getIsAdmin() + '\n');

        str.append(borrowedBooks.size()).append('\n');

        for (Book book : borrowedBooks)
            str.append(String.format("%d\n", book.getId()));

        return str.toString();
    }
}
