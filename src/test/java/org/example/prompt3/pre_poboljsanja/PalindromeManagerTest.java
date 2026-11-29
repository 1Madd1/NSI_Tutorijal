package org.example.prompt3.pre_poboljsanja;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeManagerTest {

    private PalindromeManager manager;

    @BeforeEach
    void setUp() {
        manager = new PalindromeManager();
    }

    @Test
    void addPalindrome_shouldAddNewPalindrome() {
        manager.addPalindrome("level");

        assertTrue(manager.contains("level"));
        assertEquals(1, manager.countDifferent());
        assertEquals(1, manager.getTotalOccurrences());
    }

    @Test
    void addPalindrome_shouldIncrementExistingPalindrome() {
        manager.addPalindrome("level");
        manager.addPalindrome("level");

        assertEquals(1, manager.countDifferent());
        assertEquals(2, manager.getTotalOccurrences());
    }

    @Test
    void addPalindrome_shouldSupportMultipleDifferentPalindromes() {
        manager.addPalindrome("level");
        manager.addPalindrome("radar");
        manager.addPalindrome("madam");

        assertEquals(3, manager.countDifferent());
        assertEquals(3, manager.getTotalOccurrences());
    }

    @Test
    void addPalindrome_shouldTrackOccurrencesIndependently() {
        manager.addPalindrome("level");
        manager.addPalindrome("level");
        manager.addPalindrome("radar");
        manager.addPalindrome("radar");
        manager.addPalindrome("radar");

        List<Palindrome> result = manager.getAll();

        assertEquals(2, result.get(0).getOccurrences());
        assertEquals(3, result.get(1).getOccurrences());
    }

    @Test
    void addPalindrome_shouldThrowExceptionForNull() {
        assertThrows(IllegalArgumentException.class,
                () -> manager.addPalindrome(null));
    }

    @Test
    void addPalindrome_shouldThrowExceptionForEmptyString() {
        assertThrows(IllegalArgumentException.class,
                () -> manager.addPalindrome(""));
    }

    @Test
    void addPalindrome_shouldAcceptWhitespace() {
        manager.addPalindrome(" ");

        assertTrue(manager.contains(" "));
        assertEquals(1, manager.countDifferent());
    }

    @Test
    void getAll_shouldReturnEmptyListInitially() {
        assertTrue(manager.getAll().isEmpty());
    }

    @Test
    void getAll_shouldPreserveInsertionOrder() {
        manager.addPalindrome("level");
        manager.addPalindrome("radar");
        manager.addPalindrome("madam");

        List<Palindrome> result = manager.getAll();

        assertEquals("level", result.get(0).getValue());
        assertEquals("radar", result.get(1).getValue());
        assertEquals("madam", result.get(2).getValue());
    }

    @Test
    void getAll_shouldReturnUnmodifiableList() {
        manager.addPalindrome("level");

        List<Palindrome> result = manager.getAll();

        assertThrows(UnsupportedOperationException.class,
                () -> result.add(new Palindrome("radar")));
    }

    @Test
    void getAll_shouldReturnIndependentListSnapshot() {
        manager.addPalindrome("level");

        List<Palindrome> firstResult = manager.getAll();

        manager.addPalindrome("radar");

        assertEquals(1, firstResult.size());
        assertEquals(2, manager.getAll().size());
    }

    @Test
    void getTotalOccurrences_shouldReturnZeroInitially() {
        assertEquals(0, manager.getTotalOccurrences());
    }

    @Test
    void countDifferent_shouldReturnZeroInitially() {
        assertEquals(0, manager.countDifferent());
    }

    @Test
    void contains_shouldReturnTrueForExistingPalindrome() {
        manager.addPalindrome("level");

        assertTrue(manager.contains("level"));
    }

    @Test
    void contains_shouldReturnFalseForMissingPalindrome() {
        assertFalse(manager.contains("level"));
    }

    @Test
    void contains_shouldBeCaseSensitive() {
        manager.addPalindrome("level");

        assertTrue(manager.contains("level"));
        assertFalse(manager.contains("Level"));
    }

    @Test
    void contains_shouldReturnFalseForNull() {
        assertFalse(manager.contains(null));
    }

    @Test
    void clear_shouldRemoveAllPalindromes() {
        manager.addPalindrome("level");
        manager.addPalindrome("radar");

        manager.clear();

        assertEquals(0, manager.countDifferent());
        assertEquals(0, manager.getTotalOccurrences());
        assertTrue(manager.getAll().isEmpty());
    }

    @Test
    void clear_shouldAllowAddingNewPalindromesAfterwards() {
        manager.addPalindrome("level");
        manager.clear();

        manager.addPalindrome("radar");

        assertEquals(1, manager.countDifferent());
        assertTrue(manager.contains("radar"));
    }

    @Test
    void printAll_shouldPrintCollection() {
        manager.addPalindrome("level");
        manager.addPalindrome("radar");
        manager.addPalindrome("level");

        java.io.ByteArrayOutputStream output =
                new java.io.ByteArrayOutputStream();

        java.io.PrintStream originalOut = System.out;

        try {
            System.setOut(new java.io.PrintStream(output));

            manager.printAll();

        } finally {
            System.setOut(originalOut);
        }

        String expected =
                "Palindrome collection:" + System.lineSeparator()
                        + "level (2)" + System.lineSeparator()
                        + "radar (1)" + System.lineSeparator();

        assertEquals(expected, output.toString());
    }
}

