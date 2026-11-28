package model;

import storage.Storable;

public class Book extends Item implements Storable {
    private int year;
    private String author;

    public void setYear(int year) {
        this.year = year;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public String getAuthor() {
        return author;
    }

    public Book(int id, String title, boolean available, int year, String author) {
        super(id, title, available);
        this.year = year;
        this.author = author;
    }

    public Book(String[] info) {
        super(Integer.parseInt(info[0]), info[1], Boolean.parseBoolean(info[2]));
        this.year = Integer.parseInt(info[3]);
        this.author = info[4];
    }

    @Override
    public String toString() {
        return String.format("%s\nyear of authorship : %d\nauthor : %s",super.toString(), year,author);
    }

    @Override
    public String toFileString() {
        return "book 5\n" + getId() + ';' + getTitle() + ';' + isAvailable() + ';' + year + ';' + author + '\n';
    }
}
