package org.example.prompt3.posle_poboljsanja.checker;

import java.util.Objects;
import java.util.Locale;

public class PalindromeChecker {

    public boolean isPalindrome(String word) {

        if (word == null || word.isEmpty()) {
            return false;
        }

        String normalized = word.toLowerCase(Locale.ROOT);

        int left = 0;
        int right = normalized.length() - 1;

        while (left < right) {

            int leftCodePoint = normalized.codePointAt(left);
            int rightCodePoint = normalized.codePointBefore(right + 1);

            if (leftCodePoint != rightCodePoint) {
                return false;
            }

            left += Character.charCount(leftCodePoint);
            right -= Character.charCount(rightCodePoint);
        }

        return true;
    }

    public String reverse(String word) {

        Objects.requireNonNull(word, "Word cannot be null");

        int[] codePoints = word.codePoints().toArray();

        StringBuilder reversed = new StringBuilder();

        for (int i = codePoints.length - 1; i >= 0; i--) {
            reversed.appendCodePoint(codePoints[i]);
        }

        return reversed.toString();
    }
}

