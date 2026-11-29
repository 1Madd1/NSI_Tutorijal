package org.example.prompt3.posle_poboljsanja.reader;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class DocumentReaderTest {

    private DocumentReader reader;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        reader = new DocumentReader();
    }

    @Test
    void shouldReadFileSuccessfully() throws IOException {

        Path file = tempDir.resolve("text.txt");

        Files.writeString(file, "ana bob");

        assertEquals(
                "ana bob",
                reader.readFile(file.toString())
        );
    }

    @Test
    void shouldReadEmptyFile() throws IOException {

        Path file = tempDir.resolve("empty.txt");

        Files.createFile(file);

        assertEquals("", reader.readFile(file.toString()));
    }

    @Test
    void shouldThrowExceptionForNonExistingFile() {

        Path file = tempDir.resolve("missing.txt");

        assertThrows(
                IOException.class,
                () -> reader.readFile(file.toString())
        );
    }

    @Test
    void shouldReadMultipleLines() throws IOException {

        Path file = tempDir.resolve("multiple.txt");

        Files.writeString(file, "ana\nbob\nlevel");

        assertEquals(
                "ana\nbob\nlevel",
                reader.readFile(file.toString())
        );
    }

    @Test
    void shouldReadUnicodeCharacters() throws IOException {

        Path file = tempDir.resolve("unicode.txt");

        Files.writeString(file, "čćšžđ");

        assertEquals(
                "čćšžđ",
                reader.readFile(file.toString())
        );
    }

    @Test
    void shouldWriteFileSuccessfully() throws IOException {

        Path file = tempDir.resolve("output.txt");

        reader.writeFile(file.toString(), "Hello World");

        assertEquals(
                "Hello World",
                Files.readString(file)
        );
    }

    @Test
    void shouldOverwriteExistingFile() throws IOException {

        Path file = tempDir.resolve("output.txt");

        Files.writeString(file, "Old content");

        reader.writeFile(file.toString(), "New content");

        assertEquals(
                "New content",
                Files.readString(file)
        );
    }

    @Test
    void shouldThrowExceptionForNullReadPath() {

        assertThrows(
                NullPointerException.class,
                () -> reader.readFile(null)
        );
    }

    @Test
    void shouldThrowExceptionForNullWriteContent() {

        Path file = tempDir.resolve("output.txt");

        assertThrows(
                NullPointerException.class,
                () -> reader.writeFile(file.toString(), null)
        );
    }
}

