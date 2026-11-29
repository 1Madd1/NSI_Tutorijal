package org.example.prompt3.pre_poboljsanja;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeCheckerTest {

    private final PalindromeChecker checker = new PalindromeChecker();

    static Stream<String> validPalindromes() {
        return Stream.of(
                "a",
                "aa",
                "aba",
                "level",
                "radar",
                "racecar",
                "12321",
                "1221",
                "A",
                " ",
                "あいいあ"
        );
    }

    static Stream<String> invalidPalindromes() {
        return Stream.of(
                "ab",
                "hello",
                "world",
                "12345",
                "abcde",
                "Java",
                "Level",
                "abca"
        );
    }

    @ParameterizedTest
    @MethodSource("validPalindromes")
    void isPalindrome_shouldReturnTrueForPalindromes(String word) {
        assertTrue(checker.isPalindrome(word));
    }

    @ParameterizedTest
    @MethodSource("invalidPalindromes")
    void isPalindrome_shouldReturnFalseForNonPalindromes(String word) {
        assertFalse(checker.isPalindrome(word));
    }

    @Test
    void isPalindrome_shouldReturnFalseForNull() {
        assertFalse(checker.isPalindrome(null));
    }

    @Test
    void isPalindrome_shouldReturnFalseForEmptyString() {
        assertFalse(checker.isPalindrome(""));
    }

    @Test
    void isPalindrome_shouldBeCaseSensitive() {
        assertFalse(checker.isPalindrome("Level"));
    }

    @Test
    void isPalindrome_shouldConsiderSpacesAsCharacters() {
        assertTrue(checker.isPalindrome("a a"));

        assertFalse(checker.isPalindrome("a b"));
    }

    @Test
    void reverse_shouldReverseString() {
        assertEquals("olleh", checker.reverse("hello"));
    }

    @Test
    void reverse_shouldHandlePalindrome() {
        assertEquals("level", checker.reverse("level"));
    }

    @Test
    void reverse_shouldHandleSingleCharacter() {
        assertEquals("a", checker.reverse("a"));
    }

    @Test
    void reverse_shouldHandleEmptyString() {
        assertEquals("", checker.reverse(""));
    }

    @Test
    void reverse_shouldReturnNullForNullInput() {
        assertNull(checker.reverse(null));
    }

    @Test
    void reverse_shouldPreserveSpaces() {
        assertEquals(" cba ", checker.reverse(" abc "));
    }

    @Test
    void check_shouldDelegateToIsPalindrome() {
        assertTrue(checker.check("radar"));
        assertFalse(checker.check("hello"));
        assertFalse(checker.check(null));
    }
}

