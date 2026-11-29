package org.example.prompt3.posle_poboljsanja.service;

import org.example.prompt3.posle_poboljsanja.checker.PalindromeChecker;
import org.example.prompt3.posle_poboljsanja.model.Palindrome;
import org.example.prompt3.posle_poboljsanja.processor.TextProcessor;
import org.example.prompt3.posle_poboljsanja.reader.DocumentReader;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeServiceTest {

    private PalindromeService service;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {

        service = new PalindromeService(
                new DocumentReader(),
                new TextProcessor(),
                new PalindromeChecker()
        );
    }

    @Test
    void shouldFindPalindromesInText() {

        List<Palindrome> result =
                service.processText("ana voli bob");

        assertEquals(2, result.size());

        assertEquals("ana", result.get(0).getValue());
        assertEquals("bob", result.get(1).getValue());
    }

    @Test
    void shouldCountRepeatedPalindromes() {

        List<Palindrome> result =
                service.processText("ana bob ana level bob ana");

        assertEquals(3, result.size());

        assertEquals(3, result.get(0).getOccurrences());
        assertEquals(2, result.get(1).getOccurrences());
        assertEquals(1, result.get(2).getOccurrences());
    }

    @Test
    void shouldReturnEmptyResultWhenNoPalindromeExists() {

        List<Palindrome> result =
                service.processText("java programiranje test");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldHandleEmptyText() {

        List<Palindrome> result =
                service.processText("");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldHandleOnlyPunctuation() {

        List<Palindrome> result =
                service.processText("!!! ,,, ... ---");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldIgnorePunctuation() {

        List<Palindrome> result =
                service.processText("\"Ana!\" bob, level.");

        assertEquals(3, result.size());
    }

    @Test
    void shouldHandleNumbers() {

        List<Palindrome> result =
                service.processText("12321 12345 111");

        assertEquals(2, result.size());

        assertEquals("12321", result.get(0).getValue());
        assertEquals("111", result.get(1).getValue());
    }

    @Test
    void shouldHandleUppercaseWords() {

        List<Palindrome> result =
                service.processText("ANA BOB LEVEL");

        assertEquals(3, result.size());

        assertEquals("ana", result.get(0).getValue());
    }

    @Test
    void shouldHandleUnicodeCharacters() {

        List<Palindrome> result =
                service.processText("čćč ččč čć");

        assertEquals(2, result.size());

        assertEquals("čćč", result.get(0).getValue());
        assertEquals("ččč", result.get(1).getValue());
    }

    @Test
    void shouldNotMixDiacriticCharacters() {

        List<Palindrome> result =
                service.processText("cč");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldHandleMultipleLines() {

        List<Palindrome> result =
                service.processText("ana\nbob\njava");

        assertEquals(2, result.size());
    }

    @Test
    void shouldThrowExceptionForNullText() {

        assertThrows(
                NullPointerException.class,
                () -> service.processText(null)
        );
    }

    @Test
    void shouldProcessFileSuccessfully() throws IOException {

        Path file = tempDir.resolve("text.txt");

        Files.writeString(
                file,
                "ana bob java ana"
        );

        List<Palindrome> result =
                service.processFile(file.toString());

        assertEquals(2, result.size());

        assertEquals(
                2,
                result.get(0).getOccurrences()
        );
    }

    @Test
    void shouldPropagateFileReadingException() {

        Path file = tempDir.resolve("missing.txt");

        assertThrows(
                IOException.class,
                () -> service.processFile(file.toString())
        );
    }

    @Test
    void shouldReturnIndependentResultsForEachExecution() {

        List<Palindrome> first =
                service.processText("ana ana");

        List<Palindrome> second =
                service.processText("bob");

        assertEquals(2, first.get(0).getOccurrences());

        assertEquals(1, second.size());
        assertEquals("bob", second.get(0).getValue());
        assertEquals(1, second.get(0).getOccurrences());
    }

    @Test
    void shouldHandleLargeInput() {

        String input = ("ana bob java level ").repeat(1000);

        List<Palindrome> result =
                service.processText(input);

        assertEquals(3, result.size());

        assertEquals(1000, result.get(0).getOccurrences());
        assertEquals(1000, result.get(1).getOccurrences());
        assertEquals(1000, result.get(2).getOccurrences());
    }
}


