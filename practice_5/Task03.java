package ru.mirea.oop.p5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task03 {
    // Сортировка слиянием двух списков студентов по ID.
    public static List<Student> mergeSort(List<Student> students) {
        if (students.size() <= 1) {
            return new ArrayList<>(students);
        }

        int middle = students.size() / 2;
        List<Student> left = mergeSort(students.subList(0, middle));
        List<Student> right = mergeSort(students.subList(middle, students.size()));
        return merge(left, right);
    }

    private static List<Student> merge(List<Student> left, List<Student> right) {
        List<Student> result = new ArrayList<>();
        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }
        while (i < left.size()) {
            result.add(left.get(i++));
        }
        while (j < right.size()) {
            result.add(right.get(j++));
        }
        return result;
    }

    public static void main(String[] args) {
        List<Student> first = Arrays.asList(
            new Student(107, "Олег", 4.0),
            new Student(103, "Елена", 4.6),
            new Student(109, "Артём", 4.4)
        );
        List<Student> second = Arrays.asList(
            new Student(104, "Дарья", 4.8),
            new Student(101, "Иван", 4.3),
            new Student(106, "Мария", 4.9)
        );

        List<Student> all = new ArrayList<>(first);
        all.addAll(second);
        List<Student> sorted = mergeSort(all);

        System.out.println("Общий список студентов по ID:");
        for (Student student : sorted) {
            System.out.println(student);
        }
    }
}
