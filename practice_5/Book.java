package ru.mirea.oop.p5;

public class Book implements Comparable<Book> {
    private final String title;
    private final int year;

    public Book(String title, int year) {
        this.title = title;
        this.year = year;
    }

    @Override
    public int compareTo(Book other) {
        return Integer.compare(year, other.year);
    }

    @Override
    public String toString() {
        return title + " (" + year + ")";
    }
}
