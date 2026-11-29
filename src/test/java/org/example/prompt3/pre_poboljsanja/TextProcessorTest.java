package org.example.prompt3.pre_poboljsanja;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class TextProcessorTest {

    private final TextProcessor processor = new TextProcessor();

    @Test
    void getWords_shouldSplitTextIntoWords() {
        String[] result = processor.getWords("Hello World Java");

        assertArrayEquals(
                new String[]{"hello", "world", "java"},
                result
        );
    }

    @Test
    void getWords_shouldConvertTextToLowercase() {
        String[] result = processor.getWords("JAVA Spring BOOT");

        assertArrayEquals(
                new String[]{"java", "spring", "boot"},
                result
        );
    }

    @Test
    void getWords_shouldRemovePunctuation() {
        String[] result = processor.getWords(
                "Hello, world! How are you?"
        );

        assertArrayEquals(
                new String[]{"hello", "world", "how", "are", "you"},
                result
        );
    }

    @Test
    void getWords_shouldHandleMultipleSpaces() {
        String[] result = processor.getWords(
                "Hello     world"
        );

        assertArrayEquals(
                new String[]{"hello", "world"},
                result
        );
    }

    @Test
    void getWords_shouldHandleTabsAndNewLines() {
        String[] result = processor.getWords(
                "Hello\tworld\nJava"
        );

        assertArrayEquals(
                new String[]{"hello", "world", "java"},
                result
        );
    }

    @Test
    void getWords_shouldReturnEmptyArrayForNull() {
        assertArrayEquals(
                new String[0],
                processor.getWords(null)
        );
    }

    @Test
    void getWords_shouldReturnEmptyArrayForEmptyString() {
        assertArrayEquals(
                new String[0],
                processor.getWords("")
        );
    }

    @Test
    void getWords_shouldReturnEmptyArrayForWhitespace() {
        assertArrayEquals(
                new String[0],
                processor.getWords("   \t\n  ")
        );
    }

    @Test
    void getWords_shouldPreserveNumbers() {
        String[] result = processor.getWords("Java 123 Test");

        assertArrayEquals(
                new String[]{"java", "123", "test"},
                result
        );
    }

    @Test
    void getWords_shouldPreserveUnsupportedPunctuation() {
        String[] result = processor.getWords(
                "hello;world (test)"
        );

        assertArrayEquals(
                new String[]{"hello;world", "(test)"},
                result
        );
    }

    @Test
    void getWords_shouldHandleSerbianCharacters() {
        String[] result = processor.getWords(
                "ČĆŽŠĐ"
        );

        assertArrayEquals(
                new String[]{"čćžšđ"},
                result
        );
    }

    @Test
    void removeSpaces_shouldRemoveAllWhitespace() {
        assertEquals(
                "helloworld",
                processor.removeSpaces("hello world")
        );
    }

    @Test
    void removeSpaces_shouldRemoveMultipleSpaces() {
        assertEquals(
                "helloworld",
                processor.removeSpaces("hello    world")
        );
    }

    @Test
    void removeSpaces_shouldRemoveTabsAndNewLines() {
        assertEquals(
                "helloworld",
                processor.removeSpaces("hello\t\nworld")
        );
    }

    @Test
    void removeSpaces_shouldReturnEmptyStringForWhitespace() {
        assertEquals("", processor.removeSpaces("   \t\n"));
    }

    @Test
    void removeSpaces_shouldReturnEmptyStringForEmptyInput() {
        assertEquals("", processor.removeSpaces(""));
    }

    @Test
    void removeSpaces_shouldReturnNullForNullInput() {
        assertNull(processor.removeSpaces(null));
    }

    @Test
    void removeSpaces_shouldNotRemoveNonWhitespaceCharacters() {
        assertEquals(
                "hello-world!",
                processor.removeSpaces("hello - world!")
        );
    }

    @ParameterizedTest
    @MethodSource("numberCases")
    void containsNumber_shouldReturnExpectedResult(
            String word,
            boolean expected
    ) {
        assertEquals(expected, processor.containsNumber(word));
    }

    static Stream<org.junit.jupiter.params.provider.Arguments>
    numberCases() {
        return Stream.of(
                org.junit.jupiter.params.provider.Arguments.of("hello", false),
                org.junit.jupiter.params.provider.Arguments.of("123", true),
                org.junit.jupiter.params.provider.Arguments.of("hello123", true),
                org.junit.jupiter.params.provider.Arguments.of("1hello", true),
                org.junit.jupiter.params.provider.Arguments.of("", false),
                org.junit.jupiter.params.provider.Arguments.of(" ", false),
                org.junit.jupiter.params.provider.Arguments.of("12.5", true),
                org.junit.jupiter.params.provider.Arguments.of("hello!", false),
                org.junit.jupiter.params.provider.Arguments.of(null, false),
                org.junit.jupiter.params.provider.Arguments.of("１２３", true)
        );
    }
}

