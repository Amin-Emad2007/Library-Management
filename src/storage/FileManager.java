package storage;

import model.Book;
import model.Member;
import service.Library;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

public class FileManager {
    public static class Save {
        private static void saveID(Library library, String path) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
                writer.write(String.format("%d\n", library.getCurID()));
            }

            catch (IOException e) {
                System.out.println("Something went wrong in files .");
            }
        }

        private static void saveBooks(Library library, String path) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
                for (Book book : library.getBooks()) {
                    writer.write(book.toFileString());
                    writer.flush();
                }
            }

            catch (IOException e) {
                System.out.println("Something went wrong in files .");
            }
        }

        private static void saveMembers(Library library, String path) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
                for (Member member : library.getMembers()) {
                    writer.write(member.toFileString());
                    writer.flush();
                }
            }

            catch (IOException e) {
                System.out.println("Something went wrong in files .");
            }
        }

        public static void saveAll(Library library, String storageIDPath, String storageBooksPath, String storageMembersPath) {
            saveID(library, storageIDPath);
            saveBooks(library, storageBooksPath);
            saveMembers(library, storageMembersPath);
        }
    }

    public static class Load {
        private static void loadID(Library library, String path) {
            File file = new File(path);

            if (!file.exists())
                return;

            try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
                int id = Integer.parseInt(reader.readLine());
                library.setCurID(id);
            }

            catch (IOException e) {
                System.out.println("Something went wrong in files .");
                return;
            }
        }

        private static void loadBooks(Library library, String path) {
            File file = new File(path);

            if (!file.exists())
                return;

            try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
                String line;

                while ((line = reader.readLine()) != null) {
                    if (line.equals("book 5")) {
                        line = reader.readLine();
                        String[] info = line.split(";");
                        library.getBooks().add(new Book(info));
                    }

                    else
                        break;
                }
            }

            catch (IOException e) {
                System.out.println("Something went wrong in files .");
                return;
            }
        }

        private static void loadMembers(Library library, String path) {
            File file = new File(path);

            if (!file.exists())
                return;

            try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
                String line;

                while ((line = reader.readLine()) != null) {
                    if (line.equals("member 5")) {
                        line = reader.readLine();
                        String[] info = line.split(";");

                        Member member = new Member(info);

                        int numOfBooks = Integer.parseInt(reader.readLine());
                        for (int i = 0; i < numOfBooks;i++)
                        {
                            line = reader.readLine();
                            int bookID = Integer.parseInt(line);
                            member.borrowBook(library.findBookById(bookID));
                        }

                        library.getMembers().add(member);
                    }

                    else
                        break;
                }
            }

            catch (IOException e) {
                System.out.println("Something went wrong in files .");
                return;
            }
        }

        public static void loadAll(Library library, String storageIDPath, String storageBooksPath, String storageMembersPath) {
            loadBooks(library, storageBooksPath);
            loadMembers(library, storageMembersPath);
            loadID(library, storageIDPath);
        }
    }
}
