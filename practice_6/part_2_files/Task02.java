package ru.mirea.oop.p6.files;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Task02 {
    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "notes.txt";

        try (FileReader reader = new FileReader(fileName, StandardCharsets.UTF_8)) {
            System.out.println("Содержимое файла:");
            int symbol;
            while ((symbol = reader.read()) != -1) {
                System.out.print((char) symbol);
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }
}
