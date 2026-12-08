package ru.mirea.oop.p6.files;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Task04 {
    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "notes.txt";
        File file = new File(fileName);
        if (!file.isFile()) {
            System.out.println("Файл не найден. Сначала создайте его в задании 1.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите текст для добавления: ");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter(file, StandardCharsets.UTF_8, true)) {
            writer.write(text);
            writer.write(System.lineSeparator());
            System.out.println("Текст добавлен в конец файла.");
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }
}
