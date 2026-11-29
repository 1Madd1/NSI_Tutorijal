package org.example.prompt3.posle_poboljsanja.service;

import org.example.prompt3.posle_poboljsanja.checker.PalindromeChecker;
import org.example.prompt3.posle_poboljsanja.manager.PalindromeManager;
import org.example.prompt3.posle_poboljsanja.model.Palindrome;
import org.example.prompt3.posle_poboljsanja.processor.TextProcessor;
import org.example.prompt3.posle_poboljsanja.reader.DocumentReader;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class PalindromeService {

    private final DocumentReader documentReader;
    private final TextProcessor textProcessor;
    private final PalindromeChecker palindromeChecker;

    public PalindromeService(
            DocumentReader documentReader,
            TextProcessor textProcessor,
            PalindromeChecker palindromeChecker
    ) {

        this.documentReader = Objects.requireNonNull(
                documentReader,
                "DocumentReader cannot be null"
        );

        this.textProcessor = Objects.requireNonNull(
                textProcessor,
                "TextProcessor cannot be null"
        );

        this.palindromeChecker = Objects.requireNonNull(
                palindromeChecker,
                "PalindromeChecker cannot be null"
        );
    }

    public List<Palindrome> processFile(String filePath)
            throws IOException {

        String text = documentReader.readFile(filePath);

        return processText(text);
    }

    public List<Palindrome> processText(String text) {

        Objects.requireNonNull(text, "Text cannot be null");

        String[] words = textProcessor.getWords(text);

        PalindromeManager manager = new PalindromeManager();

        for (String word : words) {

            if (palindromeChecker.isPalindrome(word)) {
                manager.addPalindrome(word);
            }
        }

        return manager.getAll();
    }
}

