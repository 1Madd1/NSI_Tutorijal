package org.example.prompt3.posle_poboljsanja.manager;

import org.example.prompt3.posle_poboljsanja.model.Palindrome;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class PalindromeManager {

    private final Map<String, Integer> palindromes =
            new LinkedHashMap<>();

    public void addPalindrome(String word) {

        Objects.requireNonNull(
                word,
                "Palindrome cannot be null"
        );

        if (word.isEmpty()) {
            throw new IllegalArgumentException(
                    "Palindrome cannot be empty"
            );
        }

        palindromes.merge(word, 1, Math::addExact);
    }

    public List<Palindrome> getAll() {

        List<Palindrome> result = new ArrayList<>();

        palindromes.forEach((value, occurrences) ->
                result.add(
                        new Palindrome(value, occurrences)
                )
        );

        return List.copyOf(result);
    }

    public int countDifferent() {
        return palindromes.size();
    }

    public int countAll() {

        return palindromes.values()
                .stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    public boolean contains(String word) {

        return word != null && palindromes.containsKey(word);
    }

    public void clear() {
        palindromes.clear();
    }
}

