package org.example.prompt3.pre_poboljsanja;

import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

public class PalindromeManager {

    private final Map<String, Palindrome> palindromes =
            new LinkedHashMap<>();

    public void addPalindrome(String word) {

        if (word == null || word.isEmpty()) {
            throw new IllegalArgumentException(
                    "Palindrome cannot be null or empty."
            );
        }

        Palindrome palindrome = palindromes.get(word);

        if (palindrome != null) {
            palindrome.increase();
        } else {
            palindromes.put(word, new Palindrome(word));
        }
    }

    public List<Palindrome> getAll() {

        return Collections.unmodifiableList(
                new ArrayList<>(palindromes.values())
        );
    }

    public int getTotalOccurrences() {

        int total = 0;

        for (Palindrome palindrome : palindromes.values()) {
            total += palindrome.getOccurrences();
        }

        return total;
    }

    public int countDifferent() {
        return palindromes.size();
    }

    public void printAll() {

        System.out.println("Palindrome collection:");

        for (Palindrome palindrome : palindromes.values()) {
            System.out.println(palindrome);
        }
    }

    public void clear() {
        palindromes.clear();
    }

    public boolean contains(String word) {
        return palindromes.containsKey(word);
    }
}

