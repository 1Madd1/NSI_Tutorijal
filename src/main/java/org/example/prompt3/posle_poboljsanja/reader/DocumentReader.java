package org.example.prompt3.posle_poboljsanja.reader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public class DocumentReader {

    public String readFile(String filePath) throws IOException {

        Objects.requireNonNull(filePath, "File path cannot be null");

        Path path = Path.of(filePath);

        return Files.readString(path, StandardCharsets.UTF_8);
    }

    public void writeFile(String filePath, String content)
            throws IOException {

        Objects.requireNonNull(filePath, "File path cannot be null");
        Objects.requireNonNull(content, "Content cannot be null");

        Path path = Path.of(filePath);

        Files.writeString(
                path,
                content,
                StandardCharsets.UTF_8
        );
    }
}

