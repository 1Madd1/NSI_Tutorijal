package org.example.prompt3.posle_poboljsanja.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeTest {

    @Test
    void shouldCreatePalindrome() {

        Palindrome palindrome = new Palindrome("ana", 1);

        assertEquals("ana", palindrome.getValue());
        assertEquals(1, palindrome.getOccurrences());
    }

    @Test
    void shouldCreatePalindromeWithMultipleOccurrences() {

        Palindrome palindrome = new Palindrome("ana", 5);

        assertEquals(5, palindrome.getOccurrences());
    }

    @Test
    void shouldRejectNullValue() {

        assertThrows(
                NullPointerException.class,
                () -> new Palindrome(null, 1)
        );
    }

    @Test
    void shouldRejectEmptyValue() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Palindrome("", 1)
        );
    }

    @Test
    void shouldRejectZeroOccurrences() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Palindrome("ana", 0)
        );
    }

    @Test
    void shouldRejectNegativeOccurrences() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Palindrome("ana", -1)
        );
    }

    @Test
    void shouldReturnCorrectStringRepresentation() {

        Palindrome palindrome = new Palindrome("ana", 3);

        assertEquals(
                "ana (3)",
                palindrome.toString()
        );
    }
}

