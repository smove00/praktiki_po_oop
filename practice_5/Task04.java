package ru.mirea.oop.p5;

import java.util.Arrays;

public class Task04 {
    public static void main(String[] args) {
        Book[] books = {
            new Book("Книга А", 2019),
            new Book("Книга Б", 2015),
            new Book("Книга В", 2023),
            new Book("Книга Г", 2017)
        };

        // Book реализует Comparable, поэтому Arrays.sort сравнивает книги по году.
        Arrays.sort(books);
        System.out.println("Книги по году издания:");
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
