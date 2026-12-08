package ru.mirea.oop.p5;

public class Task01 {
    // Сортировка студентов вставками по iDNumber.
    public static void insertionSort(Student[] students) {
        for (int i = 1; i < students.length; i++) {
            Student current = students[i];
            int j = i - 1;

            while (j >= 0 && students[j].compareTo(current) > 0) {
                students[j + 1] = students[j];
                j--;
            }
            students[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student(105, "Анна", 4.7),
            new Student(102, "Максим", 4.1),
            new Student(108, "Мария", 4.9),
            new Student(101, "Иван", 4.3)
        };

        insertionSort(students);
        System.out.println("Студенты по возрастанию ID:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
