package org.example.prompt3.pre_poboljsanja;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeMainTest {

    @TempDir
    Path tempDir;

    @Test
    void main_shouldFindPalindromesInFile() throws Exception {
        Path file = tempDir.resolve("text.txt");

        Files.writeString(
                file,
                "level radar hello madam level"
        );

        String output = runMain(file.toString());

        assertTrue(output.contains("Palindromes found: 4"));
        assertTrue(output.contains("Different palindromes: 3"));

        assertTrue(output.contains("level (2)"));
        assertTrue(output.contains("radar (1)"));
        assertTrue(output.contains("madam (1)"));
    }

    @Test
    void main_shouldHandleFileWithoutPalindromes() throws Exception {
        Path file = tempDir.resolve("text.txt");

        Files.writeString(file, "hello world java");

        String output = runMain(file.toString());

        assertTrue(output.contains("Palindromes found: 0"));
        assertTrue(output.contains("Different palindromes: 0"));
    }

    @Test
    void main_shouldHandleEmptyFile() throws Exception {
        Path file = tempDir.resolve("empty.txt");

        Files.createFile(file);

        String output = runMain(file.toString());

        assertTrue(output.contains("Palindromes found: 0"));
        assertTrue(output.contains("Different palindromes: 0"));
    }

    @Test
    void main_shouldHandleRepeatedSingleCharacterPalindromes()
            throws Exception {

        Path file = tempDir.resolve("text.txt");

        Files.writeString(file, "a a a b b");

        String output = runMain(file.toString());

        assertTrue(output.contains("Palindromes found: 5"));
        assertTrue(output.contains("Different palindromes: 2"));
        assertTrue(output.contains("a (3)"));
        assertTrue(output.contains("b (2)"));
    }

    @Test
    void main_shouldHandleMissingFile() {
        Path file = tempDir.resolve("missing.txt");

        String error = runMainWithError(file.toString());

        assertTrue(error.contains("Error reading file:"));
    }

    private String runMain(String filePath) throws Exception {
        return captureOutput(() ->
                PalindromeMain.main(new String[]{filePath})
        );
    }

    private String runMainWithError(String filePath) {
        return captureError(() ->
                PalindromeMain.main(new String[]{filePath})
        );
    }

    private String captureOutput(Runnable action) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try {
            System.setOut(new PrintStream(output));
            action.run();
        } finally {
            System.setOut(originalOut);
        }

        return output.toString();
    }

    private String captureError(Runnable action) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalErr = System.err;

        try {
            System.setErr(new PrintStream(output));
            action.run();
        } finally {
            System.setErr(originalErr);
        }

        return output.toString();
    }
}

