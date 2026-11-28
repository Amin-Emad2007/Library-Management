package ui;

import model.Book;
import model.Member;
import service.Library;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    Library library;
    Scanner input = new Scanner(System.in);

    public Menu(Library library) {
        this.library = library;
    }

    public void start() throws Exception {

        System.out.println("Welcome to the library ...\n");

        while (true) {
            System.out.println("How can we help you :");
            System.out.println("1. Log in");
            System.out.println("2. Sign up");
            System.out.println("3. Exit");

            int type = input.nextInt();
            switch (type) {
                case 1: {
                    Member member = null;
                    String email;
                    String password;

                    input.nextLine();

                    System.out.println("Enter your email : ");
                    email = input.nextLine();
                    System.out.println("Enter your password : ");
                    password = input.nextLine();

                    member = library.logIn(email, password);

                    if (member == null) {
                        System.out.println("Could not find the user");
                        break;
                    }

                    System.out.printf("Welcome back \"%s\"...\n", member.getName());

                    outer:
                    {
                        while (true) {
                            System.out.println("How can we help you :\n");

                            if (member.getIsAdmin())
                                System.out.println("0. Show Members");

                            System.out.println("1. Show books");
                            System.out.println("2. Borrow a book by ID");
                            System.out.println("3. Return a book by ID");
                            System.out.println("4. Show borrowed books");
                            System.out.println("5. Search for a book by title");
                            System.out.println("6. Add book");
                            System.out.println("7. Remove a book");
                            System.out.println("8. Log out");

                            int innerType = input.nextInt();
                            switch (innerType) {
                                case 0: {
                                    if (!member.getIsAdmin()) {
                                        System.out.println("Only admins are allowed to see other members");
                                        break;
                                    }

                                    ArrayList<Member> members = library.getMembers();

                                    for (Member user : members) {
                                        System.out.println("------------------------------");
                                        System.out.printf("Name : %s\nID : %d\nEmail : %s\nPassword : %s\nIs admin : %b\n",
                                                user.getName(), user.getId(), user.getEmail(), user.getPassword(), user.getIsAdmin());
                                        System.out.println("------------------------------");
                                    }

                                    break;
                                }

                                case 1: {
                                    ArrayList<Book> books = library.getBooks();

                                    for (Book book : books) {
                                        System.out.println("------------------------------");
                                        System.out.printf("Title : %s\nAvailable : %b\nYear : %d\nAuthor : %s\nID : %d\n",
                                                book.getTitle(), book.isAvailable(), book.getYear(), book.getAuthor(), book.getId());
                                        System.out.println("------------------------------");
                                    }

                                    break;
                                }

                                case 2: {
                                    System.out.println("Enter the ID of the book that you want to borrow :");

                                    int id = input.nextInt();

                                    if (!library.borrowBook(member.getId(), id))
                                        System.out.println("The book is not available");
                                    else
                                        System.out.println("Done");

                                    break;
                                }

                                case 3: {
                                    if (member.numberOfBorrowedBooks() == 0) {
                                        System.out.println("You did not borrow any book recently");
                                        continue;
                                    }

                                    System.out.println("Enter the ID of the book that you want to return :");

                                    int id = input.nextInt();

                                    if (!library.returnBook(member.getId(), id))
                                        System.out.println("The book is not in your library");
                                    else
                                        System.out.println("Done");

                                    break;
                                }

                                case 4: {
                                    ArrayList<Book> books = member.borrowedBooks;

                                    if (books.isEmpty()) {
                                        System.out.println("No books are borrowed by you");
                                    }

                                    for (Book book : books) {
                                        System.out.println("------------------------------");
                                        System.out.printf("Title : %s\nYear : %d\nAuthor : %s\nID : %d\n",
                                                book.getTitle(), book.getYear(), book.getAuthor(), book.getId());
                                        System.out.println("------------------------------");
                                    }

                                    break;
                                }

                                case 5: {
                                    input.nextLine();

                                    System.out.println("Enter the title of the book : ");
                                    String title = input.nextLine();

                                    ArrayList<Book> books = library.findBookByTitle(title);

                                    if (books.isEmpty()) {
                                        System.out.println("No books found");
                                        break;
                                    }

                                    System.out.println("searching founds : ");

                                    for (Book book : books) {
                                        System.out.println("------------------------------");
                                        System.out.printf("Title : %s\nYear : %d\nAuthor : %s\nID : %d\n",
                                                book.getTitle(), book.getYear(), book.getAuthor(), book.getId());
                                        System.out.println("------------------------------");
                                    }

                                    break;
                                }

                                case 6: {
                                    if (!member.getIsAdmin()) {
                                        System.out.println("Only admins are allowed to add books");
                                        break;
                                    }

                                    String title;
                                    String author;
                                    int year;

                                    input.nextLine();

                                    System.out.println("Enter the title of the new book : ");
                                    title = input.nextLine();

                                    System.out.println("Enter the author of the new book : ");
                                    author = input.nextLine();

                                    System.out.println("Enter the year of the new book : ");
                                    year = input.nextInt();

                                    if (library.addBook(title, author, year))
                                        System.out.println("Done");
                                    else
                                        System.out.println("This format is not available");

                                    break;
                                }

                                case 7: {
                                    if (!member.getIsAdmin()) {
                                        System.out.println("Only admins are allowed to remove books");
                                        break;
                                    }

                                    int id;

                                    System.out.println("Enter the id of the book that you like to remove :");
                                    id = input.nextInt();

                                    if (library.removeBookByID(id))
                                        System.out.println("Done");
                                    else
                                        System.out.println("Book not available");

                                    break;
                                }

                                case 8: {
                                    break outer;
                                }

                                default: {
                                    System.out.println("Choose from numbers");
                                }
                            }
                        }
                    }

                    break;
                }


                case 2 : {
                    String name;
                    String email;
                    String password;

                    input.nextLine();

                    System.out.println("Enter you name :");
                    name = input.nextLine();
                    System.out.println("Enter you email :");
                    email = input.nextLine();
                    System.out.println("Enter you password :");
                    password = input.nextLine();

                    if (library.signUp(name, email, password))
                        System.out.println("Done");
                    else
                        System.out.println("This format is not available");

                    break;
                }

                case 3 : {
                    return;
                }

                default: {
                    System.out.println("Choose from numbers");
                }
            }
        }
    }
}