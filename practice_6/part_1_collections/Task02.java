package ru.mirea.oop.p6.collections;

import java.util.LinkedList;

public class Task02 {
    static class Person {
        private final String name;

        Person(String name) {
            this.name = name;
        }

        String getName() {
            return name;
        }
    }

    public static void main(String[] args) {
        LinkedList<String> countries = new LinkedList<>();
        countries.add("Германия");
        countries.add("Франция");
        countries.addFirst("Испания");
        countries.addLast("Италия");
        countries.add(1, "Дания");

        System.out.println("Первый элемент: " + countries.getFirst());
        System.out.println("Последний элемент: " + countries.getLast());
        countries.removeFirst();
        countries.removeLast();
        countries.remove("Германия");

        System.out.println("Оставшиеся страны:");
        for (String country : countries) {
            System.out.println(country);
        }

        LinkedList<Person> people = new LinkedList<>();
        people.add(new Person("Иван"));
        people.addFirst(new Person("Анна"));
        people.addLast(new Person("Мария"));
        people.remove(1);

        System.out.println("Список людей:");
        for (Person person : people) {
            System.out.println(person.getName());
        }
    }
}
