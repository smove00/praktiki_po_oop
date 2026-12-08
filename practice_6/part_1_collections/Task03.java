package ru.mirea.oop.p6.collections;

import java.util.Comparator;

public class Task03 {
    public static void main(String[] args) {
        MyArrayList<Integer> numbers = new MyArrayList<>();
        for (int i = 12; i >= 1; i--) {
            numbers.add(i);
        }
        numbers.add(0, 20);
        numbers.set(1, 15);
        numbers.remove(Integer.valueOf(8));

        System.out.println("Размер списка: " + numbers.size());
        System.out.println("Первый элемент: " + numbers.get(0));
        System.out.println("Есть число 5: " + numbers.contains(5));
        numbers.sort(Comparator.naturalOrder());

        System.out.println("Отсортированный список:");
        for (Integer number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
    }
}
