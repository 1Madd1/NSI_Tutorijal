package org.example.prompt3.posle_poboljsanja.manager;

import org.example.prompt3.posle_poboljsanja.model.Palindrome;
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
    void shouldAddPalindrome() {

        manager.addPalindrome("ana");

        assertEquals(1, manager.countDifferent());
        assertEquals(1, manager.countAll());
    }

    @Test
    void shouldIncreaseOccurrencesForDuplicate() {

        manager.addPalindrome("ana");
        manager.addPalindrome("ana");
        manager.addPalindrome("ana");

        assertEquals(1, manager.countDifferent());
        assertEquals(3, manager.countAll());

        assertEquals(
                3,
                manager.getAll().get(0).getOccurrences()
        );
    }

    @Test
    void shouldRecognizeDifferentStringInstances() {

        String first = new String("ana");
        String second = new String("ana");

        manager.addPalindrome(first);
        manager.addPalindrome(second);

        assertEquals(1, manager.countDifferent());
        assertEquals(2, manager.countAll());
    }

    @Test
    void shouldAddDifferentPalindromes() {

        manager.addPalindrome("ana");
        manager.addPalindrome("bob");
        manager.addPalindrome("level");

        assertEquals(3, manager.countDifferent());
    }

    @Test
    void shouldCountDifferentAndTotalOccurrences() {

        manager.addPalindrome("ana");
        manager.addPalindrome("bob");
        manager.addPalindrome("ana");
        manager.addPalindrome("level");

        assertEquals(3, manager.countDifferent());
        assertEquals(4, manager.countAll());
    }

    @Test
    void shouldReturnFalseForUnknownPalindrome() {

        assertFalse(manager.contains("ana"));
    }

    @Test
    void shouldReturnTrueForExistingPalindrome() {

        manager.addPalindrome("ana");

        assertTrue(manager.contains("ana"));
    }

    @Test
    void shouldReturnFalseForNullContains() {

        assertFalse(manager.contains(null));
    }

    @Test
    void shouldClearAllPalindromes() {

        manager.addPalindrome("ana");
        manager.addPalindrome("bob");

        manager.clear();

        assertEquals(0, manager.countDifferent());
        assertEquals(0, manager.countAll());
        assertTrue(manager.getAll().isEmpty());
    }

    @Test
    void shouldRejectNullPalindrome() {

        assertThrows(
                NullPointerException.class,
                () -> manager.addPalindrome(null)
        );
    }

    @Test
    void shouldRejectEmptyPalindrome() {

        assertThrows(
                IllegalArgumentException.class,
                () -> manager.addPalindrome("")
        );
    }

    @Test
    void shouldPreserveInsertionOrder() {

        manager.addPalindrome("bob");
        manager.addPalindrome("ana");
        manager.addPalindrome("level");

        List<Palindrome> result = manager.getAll();

        assertEquals("bob", result.get(0).getValue());
        assertEquals("ana", result.get(1).getValue());
        assertEquals("level", result.get(2).getValue());
    }

    @Test
    void shouldReturnUnmodifiableCollection() {

        manager.addPalindrome("ana");

        List<Palindrome> result = manager.getAll();

        assertThrows(
                UnsupportedOperationException.class,
                result::clear
        );
    }

    @Test
    void shouldNotExposeInternalCollection() {

        manager.addPalindrome("ana");

        List<Palindrome> result = manager.getAll();

        result.get(0);

        manager.addPalindrome("bob");

        assertEquals(2, manager.countDifferent());
    }
}

