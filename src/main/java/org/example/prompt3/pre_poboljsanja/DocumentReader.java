package org.example.prompt3.pre_poboljsanja;

import java.io.IOException;
import java.nio.file.Files;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;

public class DocumentReader {

    public String readFile(String path) throws IOException {

        StringBuilder text = new StringBuilder();

        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(path), StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {
                text.append(line).append(" ");
            }
        }

        return text.toString();
    }

    public void writeFile(String path, String content) throws IOException {

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(path), StandardCharsets.UTF_8)) {

            writer.write(content);
        }
    }
}


