package org.example.prompt3.pre_poboljsanja;

import java.util.Locale;

public class TextProcessor {

    public String[] getWords(String text) {

        if (text == null || text.trim().isEmpty()) {
            return new String[0];
        }

        text = text.toLowerCase(Locale.ROOT);

        text = text.replaceAll("[.,!?:]", "");

        return text.trim().split("\\s+");
    }

    public String removeSpaces(String word) {

        if (word == null) {
            return null;
        }

        return word.replaceAll("\\s+", "");
    }

    public boolean containsNumber(String word) {

        if (word == null) {
            return false;
        }

        for (int i = 0; i < word.length(); i++) {

            if (Character.isDigit(word.charAt(i))) {
                return true;
            }
        }

        return false;
    }
}


