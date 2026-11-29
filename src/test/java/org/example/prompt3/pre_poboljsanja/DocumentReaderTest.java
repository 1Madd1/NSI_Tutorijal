package org.example.prompt3.pre_poboljsanja;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class DocumentReaderTest {

    private final DocumentReader documentReader = new DocumentReader();

    @TempDir
    Path tempDir;

    @Test
    void readFile_shouldReadExistingFile() throws IOException {
        Path file = tempDir.resolve("test.txt");
        Files.writeString(file, "Hello World");

        String result = documentReader.readFile(file.toString());

        assertEquals("Hello World ", result);
    }

    @Test
    void readFile_shouldReturnEmptyStringForEmptyFile() throws IOException {
        Path file = tempDir.resolve("empty.txt");
        Files.createFile(file);

        String result = documentReader.readFile(file.toString());

        assertEquals("", result);
    }

    @Test
    void readFile_shouldPreserveUtf8Characters() throws IOException {
        Path file = tempDir.resolve("utf8.txt");
        Files.writeString(file, "ČĆŽŠĐ", StandardCharsets.UTF_8);

        String result = documentReader.readFile(file.toString());

        assertEquals("ČĆŽŠĐ ", result);
    }

    @Test
    void readFile_shouldAppendSpaceAfterEveryLine() throws IOException {
        Path file = tempDir.resolve("multiple.txt");
        Files.writeString(file, "First\nSecond\nThird");

        String result = documentReader.readFile(file.toString());

        assertEquals("First Second Third ", result);
    }

    @Test
    void readFile_shouldThrowExceptionForMissingFile() {
        Path file = tempDir.resolve("missing.txt");

        assertThrows(IOException.class,
                () -> documentReader.readFile(file.toString()));
    }

    @Test
    void readFile_shouldThrowExceptionForDirectory() {
        Path directory = tempDir.resolve("directory");
        assertDoesNotThrow(() -> Files.createDirectory(directory));

        assertThrows(IOException.class,
                () -> documentReader.readFile(directory.toString()));
    }

    @Test
    void writeFile_shouldWriteContent() throws IOException {
        Path file = tempDir.resolve("output.txt");

        documentReader.writeFile(file.toString(), "Hello World");

        assertEquals("Hello World", Files.readString(file));
    }

    @Test
    void writeFile_shouldOverwriteExistingContent() throws IOException {
        Path file = tempDir.resolve("output.txt");
        Files.writeString(file, "Old content");

        documentReader.writeFile(file.toString(), "New content");

        assertEquals("New content", Files.readString(file));
    }

    @Test
    void writeFile_shouldCreateFileIfItDoesNotExist() throws IOException {
        Path file = tempDir.resolve("new.txt");

        documentReader.writeFile(file.toString(), "New file");

        assertTrue(Files.exists(file));
        assertEquals("New file", Files.readString(file));
    }

    @Test
    void writeFile_shouldHandleEmptyContent() throws IOException {
        Path file = tempDir.resolve("empty.txt");

        documentReader.writeFile(file.toString(), "");

        assertEquals("", Files.readString(file));
    }

    @Test
    void writeFile_shouldPreserveUtf8Characters() throws IOException {
        Path file = tempDir.resolve("utf8.txt");

        documentReader.writeFile(file.toString(), "ČĆŽŠĐ");

        assertEquals("ČĆŽŠĐ", Files.readString(file));
    }

    @Test
    void writeFile_shouldThrowExceptionForNullPath() {
        assertThrows(NullPointerException.class,
                () -> documentReader.writeFile(null, "Content"));
    }

    @Test
    void writeFile_shouldThrowExceptionForNullContent() throws IOException {
        Path file = tempDir.resolve("null.txt");

        assertThrows(NullPointerException.class,
                () -> documentReader.writeFile(file.toString(), null));
    }
}

