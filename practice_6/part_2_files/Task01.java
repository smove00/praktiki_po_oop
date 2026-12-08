package ru.mirea.oop.p6.files;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Task01 {
    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "notes.txt";
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите текст для записи: ");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter(fileName, StandardCharsets.UTF_8, false)) {
            writer.write(text);
            writer.write(System.lineSeparator());
            System.out.println("Текст записан в файл " + fileName);
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }
}
