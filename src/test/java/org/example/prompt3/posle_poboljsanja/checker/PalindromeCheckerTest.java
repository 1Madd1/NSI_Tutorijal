package org.example.prompt3.posle_poboljsanja.checker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeCheckerTest {

    private PalindromeChecker checker;

    @BeforeEach
    void setUp() {
        checker = new PalindromeChecker();
    }

    @Test
    void shouldRecognizePalindrome() {
        assertTrue(checker.isPalindrome("ana"));
    }

    @Test
    void shouldRecognizeTwoCharacterPalindrome() {
        assertTrue(checker.isPalindrome("aa"));
    }

    @Test
    void shouldRecognizeSingleCharacterAsPalindrome() {
        assertTrue(checker.isPalindrome("a"));
    }

    @Test
    void shouldNotRecognizeEmptyStringAsPalindrome() {
        assertFalse(checker.isPalindrome(""));
    }

    @Test
    void shouldReturnFalseForNull() {
        assertFalse(checker.isPalindrome(null));
    }

    @Test
    void shouldRejectNonPalindrome() {
        assertFalse(checker.isPalindrome("java"));
    }

    @Test
    void shouldIgnoreLetterCase() {
        assertTrue(checker.isPalindrome("Ana"));
    }

    @Test
    void shouldRecognizeNumericPalindrome() {
        assertTrue(checker.isPalindrome("12321"));
    }

    @Test
    void shouldRejectNonPalindromeNumber() {
        assertFalse(checker.isPalindrome("12345"));
    }

    @Test
    void shouldPreserveDiacriticDifferences() {
        assertTrue(checker.isPalindrome("čćč"));
        assertFalse(checker.isPalindrome("cč"));
    }

    @Test
    void shouldReverseString() {
        assertEquals("avaj", checker.reverse("java"));
    }

    @Test
    void shouldReverseSingleCharacter() {
        assertEquals("a", checker.reverse("a"));
    }

    @Test
    void shouldReverseEmptyString() {
        assertEquals("", checker.reverse(""));
    }

    @Test
    void shouldThrowExceptionWhenReversingNull() {
        assertThrows(
                NullPointerException.class,
                () -> checker.reverse(null)
        );
    }

    @Test
    void shouldReverseUnicodeSupplementaryCharacters() {

        String input = "A\uD83D\uDE00B";

        assertEquals("B\uD83D\uDE00A", checker.reverse(input));
    }
}

