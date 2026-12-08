package ru.mirea.oop.p5;

import java.util.Comparator;

public class SortingStudentsByGPA implements Comparator<Student> {
    @Override
    public int compare(Student first, Student second) {
        int result = Double.compare(second.getGpa(), first.getGpa());
        if (result != 0) {
            return result;
        }
        return Integer.compare(first.getIDNumber(), second.getIDNumber());
    }
}
