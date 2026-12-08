package ru.mirea.oop.p5;

import java.util.Comparator;

public class Task02 {
    // Быстрая сортировка с использованием Comparator.
    public static void quickSort(Student[] students, int left, int right,
                                 Comparator<Student> comparator) {
        if (left >= right) return;

        int i = left;
        int j = right;
        Student pivot = students[(left + right) / 2];

        while (i <= j) {
            while (comparator.compare(students[i], pivot) < 0) {
                i++;
            }
            while (comparator.compare(students[j], pivot) > 0) {
                j--;
            }
            if (i <= j) {
                Student temp = students[i];
                students[i] = students[j];
                students[j] = temp;
                i++;
                j--;
            }
        }

        if (left < j) {
            quickSort(students, left, j, comparator);
        }
        if (i < right) {
            quickSort(students, i, right, comparator);
        }
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student(105, "Анна", 4.7),
            new Student(102, "Максим", 4.1),
            new Student(108, "Мария", 4.9),
            new Student(101, "Иван", 4.3)
        };

        quickSort(students, 0, students.length - 1, new SortingStudentsByGPA());
        System.out.println("Студенты по убыванию среднего балла:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
