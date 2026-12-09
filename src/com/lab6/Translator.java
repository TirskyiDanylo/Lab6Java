package com.lab6;

import java.util.HashMap;
import java.util.Map;

public class Translator {

    // словник: англійське слово -> українське слово
    private Map<String, String> dictionary = new HashMap<>();

    public void addWord(String english, String ukrainian) {
        // ключ зберігаємо маленькими літерами, щоб "Cat" і "cat" було одне слово
        dictionary.put(english.trim().toLowerCase(), ukrainian.trim());
    }

    public String translate(String phrase) {
        String[] words = phrase.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (word.isEmpty()) {
                continue;
            }
            // відділяємо розділові знаки на початку і в кінці слова
            int start = 0;
            int end = word.length();
            while (start < end && !Character.isLetter(word.charAt(start))) {
                start++;
            }
            while (end > start && !Character.isLetter(word.charAt(end - 1))) {
                end--;
            }
            String prefix = word.substring(0, start);
            String core = word.substring(start, end);
            String suffix = word.substring(end);

            String translated = dictionary.get(core.toLowerCase());
            if (translated == null) {
                // слова немає в словнику - залишаємо як є в квадратних дужках
                translated = core.isEmpty() ? "" : "[" + core + "]";
            }
            if (translated.isEmpty() && prefix.isEmpty() && suffix.isEmpty()) {
                // наприклад артикль "a" - в українській не перекладається
                continue;
            }
            // з великої літери тільки перше слово фрази
            if (result.length() == 0 && !translated.isEmpty()) {
                translated = Character.toUpperCase(translated.charAt(0)) + translated.substring(1);
            }

            if (result.length() > 0) {
                result.append(" ");
            }
            result.append(prefix).append(translated).append(suffix);
        }
        return result.toString();
    }

    public int size() {
        return dictionary.size();
    }

    public Map<String, String> getDictionary() {
        return dictionary;
    }
}
