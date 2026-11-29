package org.example.prompt3.posle_poboljsanja.processor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextProcessorTest {

    private TextProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new TextProcessor();
    }

    @Test
    void shouldSplitWords() {

        String[] result = processor.getWords("ana voli bob");

        assertArrayEquals(
                new String[]{"ana", "voli", "bob"},
                result
        );
    }

    @Test
    void shouldConvertTextToLowerCase() {

        String[] result = processor.getWords("ANA BOB");

        assertArrayEquals(
                new String[]{"ana", "bob"},
                result
        );
    }

    @Test
    void shouldHandleMultipleSpaces() {

        String[] result = processor.getWords("ana   bob");

        assertArrayEquals(
                new String[]{"ana", "bob"},
                result
        );
    }

    @Test
    void shouldHandleTabs() {

        String[] result = processor.getWords("ana\tbob");

        assertArrayEquals(
                new String[]{"ana", "bob"},
                result
        );
    }

    @Test
    void shouldHandleNewLines() {

        String[] result = processor.getWords("ana\nbob");

        assertArrayEquals(
                new String[]{"ana", "bob"},
                result
        );
    }

    @Test
    void shouldIgnorePunctuation() {

        String[] result =
                processor.getWords("\"Ana\", voli bob!");

        assertArrayEquals(
                new String[]{"ana", "voli", "bob"},
                result
        );
    }

    @Test
    void shouldTreatHyphenAsSeparator() {

        String[] result = processor.getWords("ana-bob");

        assertArrayEquals(
                new String[]{"ana", "bob"},
                result
        );
    }

    @Test
    void shouldHandleEmptyText() {

        String[] result = processor.getWords("");

        assertArrayEquals(new String[0], result);
    }

    @Test
    void shouldHandleOnlyWhitespace() {

        String[] result = processor.getWords("   \t\n ");

        assertArrayEquals(new String[0], result);
    }

    @Test
    void shouldPreserveNumbers() {

        String[] result = processor.getWords("ana123 12321");

        assertArrayEquals(
                new String[]{"ana123", "12321"},
                result
        );
    }

    @Test
    void shouldPreserveDiacriticCharacters() {

        String[] result = processor.getWords("Čačak Šuma");

        assertArrayEquals(
                new String[]{"čačak", "šuma"},
                result
        );
    }

    @Test
    void shouldPreserveCombiningMarks() {

        String input = "c\u030C";

        String[] result = processor.getWords(input);

        assertArrayEquals(
                new String[]{input},
                result
        );
    }

    @Test
    void shouldSplitPunctuationBetweenWords() {

        String[] result = processor.getWords("ana,bob;level");

        assertArrayEquals(
                new String[]{"ana", "bob", "level"},
                result
        );
    }

    @Test
    void shouldThrowExceptionForNull() {

        assertThrows(
                NullPointerException.class,
                () -> processor.getWords(null)
        );
    }
}

