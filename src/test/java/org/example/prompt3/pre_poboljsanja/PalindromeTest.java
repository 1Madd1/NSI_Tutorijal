package org.example.prompt3.pre_poboljsanja;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeTest {

    @Test
    void constructor_shouldCreatePalindrome() {
        Palindrome palindrome = new Palindrome("level");

        assertEquals("level", palindrome.getValue());
        assertEquals(1, palindrome.getOccurrences());
    }

    @Test
    void constructor_shouldThrowExceptionForNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Palindrome(null));
    }

    @Test
    void constructor_shouldThrowExceptionForEmptyString() {
        assertThrows(IllegalArgumentException.class,
                () -> new Palindrome(""));
    }

    @Test
    void constructor_shouldAcceptWhitespace() {
        Palindrome palindrome = new Palindrome(" ");

        assertEquals(" ", palindrome.getValue());
    }

    @Test
    void constructor_shouldAcceptSingleCharacter() {
        Palindrome palindrome = new Palindrome("a");

        assertEquals("a", palindrome.getValue());
    }

    @Test
    void increase_shouldIncrementOccurrences() {
        Palindrome palindrome = new Palindrome("level");

        palindrome.increase();

        assertEquals(2, palindrome.getOccurrences());
    }

    @Test
    void increase_shouldSupportMultipleIncrements() {
        Palindrome palindrome = new Palindrome("level");

        for (int i = 0; i < 99; i++) {
            palindrome.increase();
        }

        assertEquals(100, palindrome.getOccurrences());
    }

    @Test
    void getValue_shouldAlwaysReturnOriginalValue() {
        Palindrome palindrome = new Palindrome("radar");

        palindrome.increase();
        palindrome.increase();

        assertEquals("radar", palindrome.getValue());
    }

    @Test
    void toString_shouldReturnValueAndOccurrences() {
        Palindrome palindrome = new Palindrome("level");

        assertEquals("level (1)", palindrome.toString());
    }

    @Test
    void toString_shouldReflectUpdatedOccurrences() {
        Palindrome palindrome = new Palindrome("level");

        palindrome.increase();
        palindrome.increase();

        assertEquals("level (3)", palindrome.toString());
    }
}
