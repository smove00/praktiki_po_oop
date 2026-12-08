package ru.mirea.oop.p6.collections;

import java.util.ArrayList;

public class Task01 {
    public static void main(String[] args) {
        ArrayList<String> countries = new ArrayList<>();
        countries.add("Германия");
        countries.add("Франция");
        countries.add("Испания");
        countries.add(1, "Италия");

        System.out.println("Второй элемент: " + countries.get(1));
        countries.set(1, "Дания");
        System.out.println("Количество элементов: " + countries.size());
        System.out.println("Есть Германия: " + countries.contains("Германия"));

        countries.remove("Германия");
        countries.remove(0);
        System.out.println("Список после удаления:");
        for (String country : countries) {
            System.out.println(country);
        }

        Object[] array = countries.toArray();
        System.out.println("Размер массива: " + array.length);
    }
}
