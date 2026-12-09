package com.lab6;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {

    public static void main(String[] args) {
        Translator translator = new Translator();
        fillDictionary(translator);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Перекладач з англійської мови. У словнику " + translator.size() + " слів.");

        boolean running = true;
        while (running) {
            System.out.println("\n--- МЕНЮ ---");
            System.out.println("1. Перекласти фразу");
            System.out.println("2. Додати слово до словника");
            System.out.println("3. Показати словник");
            System.out.println("0. Вихід");
            System.out.print("Оберіть дію: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Введіть фразу англійською: ");
                    String phrase = scanner.nextLine();
                    if (phrase.trim().isEmpty()) {
                        System.out.println("Фраза порожня.");
                    } else {
                        System.out.println("Переклад: " + translator.translate(phrase));
                    }
                    break;
                case "2":
                    System.out.print("Англійське слово: ");
                    String en = scanner.nextLine();
                    System.out.print("Український переклад: ");
                    String ua = scanner.nextLine();
                    if (en.trim().isEmpty() || ua.trim().isEmpty() || en.trim().contains(" ")) {
                        System.out.println("Помилка: потрібно ввести одне англійське слово і його переклад.");
                    } else {
                        translator.addWord(en, ua);
                        System.out.println("Додано: " + en.trim().toLowerCase() + " - " + ua.trim());
                    }
                    break;
                case "3":
                    // TreeMap тільки для гарного виводу за алфавітом
                    Map<String, String> sorted = new TreeMap<>(translator.getDictionary());
                    System.out.println("Словник (" + sorted.size() + " слів):");
                    for (Map.Entry<String, String> e : sorted.entrySet()) {
                        String value = e.getValue().isEmpty() ? "(не перекладається)" : e.getValue();
                        System.out.println("  " + e.getKey() + " - " + value);
                    }
                    break;
                case "0":
                    running = false;
                    System.out.println("Роботу програми завершено.");
                    break;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
        scanner.close();
    }

    private static void fillDictionary(Translator t) {
        t.addWord("i", "я");
        t.addWord("you", "ти");
        t.addWord("we", "ми");
        t.addWord("love", "люблю");
        t.addWord("like", "люблю");
        t.addWord("learn", "вчимо");
        t.addWord("study", "навчаюсь");
        t.addWord("at", "в");
        t.addWord("in", "в");
        t.addWord("university", "університеті");
        t.addWord("java", "Java");
        t.addWord("programming", "програмування");
        t.addWord("my", "мій");
        t.addWord("friend", "друг");
        t.addWord("is", "є");
        t.addWord("a", ""); // артикль, в українській мові його немає
        t.addWord("good", "хороший");
        t.addWord("student", "студент");
        t.addWord("hello", "привіт");
        t.addWord("world", "світ");
        t.addWord("cat", "кіт");
        t.addWord("dog", "собака");
        t.addWord("and", "і");
        t.addWord("book", "книга");
        t.addWord("read", "читаю");
    }
}
