package com.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        CalculatorService service = new CalculatorService();
        List<String> history = new ArrayList<>();

        System.out.println("""
                Доступные команды:
                Операции: +, -, *, /
                Служебные: clear, history, save [file], load [file], exit
                По умолчанию файл: history.txt
                """);
        while (true) {
            String line = readLine(scan, "Введите команду/операцию: ");
            String[] tokens = line.split("\\s+");
            String cmd = tokens[0].toLowerCase();
            String fileArg = tokens.length > 1 ? tokens[1] : "history.txt";

            try {
                switch (cmd) {
                    case "exit" -> {
                        System.out.println("До встречи!");
                        return;
                    }
                    case "clear" -> {
                        history.clear();
                        System.out.println("История очищена");
                        continue;
                    }
                    case "history" -> {
                        printHistory(history);
                        continue;
                    }
                    case "save" -> {
                        saveHistory(history, fileArg);
                        System.out.println("История сохранена в: " + fileArg);
                        continue;
                    }
                    case "load" -> {
                        history = loadHistory(fileArg);
                        System.out.println("История загружена из: " + fileArg);
                        continue;
                    }
                }

                if (!CalculatorService.Operation.isBinary(cmd)) {
                    System.out.println("Незнакомая операция/команда");
                    continue;
                }

                double a = readDouble(scan, "Введите первое число: ");
                double b = readDouble(scan, "Введите второе число: ");

                double res = service.calculate(a, b, cmd);
                String record = String.format("%.2f %s %.2f = %.2f", a, cmd, b, res);
                history.add(record);
                System.out.printf("Результат: %.2f", res);
            } catch (ArithmeticException ae) {
                System.out.println("Ошибка: " + ae.getMessage() );
            } catch (IllegalArgumentException iae) {
                System.out.println("Ошибка: " + iae.getMessage());
            } catch (IOException ioe) {
                System.out.println("Ошибка: " + ioe.getMessage());
            }
        }
    }

    private static String readLine(Scanner scanner, String prompt) {
        while(true) {
            System.out.println(prompt);
            String s = scanner.nextLine().toLowerCase().trim();
            if (!s.isEmpty()) {
                return s;
            }
            //System.out.println("Незнакомая команда/операция. Попробуйте еще раз");
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);
            String s = scanner.nextLine().toLowerCase().trim().replace(',', '.');
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Некорректное число");
            }
        }
    }

    private static void printHistory(List<String> history) {
        if(history.isEmpty()) {
            System.out.println("История пуста");
            return;
        }
        System.out.println("История:");
        for(String s : history) {
            System.out.println(s);
        }
    }

    private static void saveHistory(List<String> history, String fileName) throws IOException {
        Path path = Paths.get(fileName);
        Files.write(path, history, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    private static List<String> loadHistory(String fileName) throws IOException {
        Path path = Paths.get(fileName);
        if (!Files.exists(path)) throw new NoSuchFileException(fileName);
        return new ArrayList<>(Files.readAllLines(path, StandardCharsets.UTF_8));
    }
}
