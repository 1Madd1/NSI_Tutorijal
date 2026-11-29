
package org.example.prompt3.posle_poboljsanja;

import org.example.prompt3.posle_poboljsanja.checker.PalindromeChecker;
import org.example.prompt3.posle_poboljsanja.model.Palindrome;
import org.example.prompt3.posle_poboljsanja.processor.TextProcessor;
import org.example.prompt3.posle_poboljsanja.reader.DocumentReader;
import org.example.prompt3.posle_poboljsanja.service.PalindromeService;

import java.io.IOException;
import java.util.List;

public class PalindromeMain2 {

    public static void main(String[] args) {

        String filename = "E:\\Djordje\\elfak\\Master\\NSI\\Tutorijal\\NSI_Tutorijal\\src\\main\\java\\org\\example\\prompt3\\posle_poboljsanja\\text.txt";

        PalindromeService service = new PalindromeService(
                new DocumentReader(),
                new TextProcessor(),
                new PalindromeChecker()
        );

        try {

            List<Palindrome> palindromes =
                    service.processFile(filename);

            int totalOccurrences = palindromes.stream()
                    .mapToInt(Palindrome::getOccurrences)
                    .sum();

            System.out.println(
                    "Palindromes found: " + totalOccurrences
            );

            System.out.println(
                    "Different palindromes: " + palindromes.size()
            );

            System.out.println("Palindrome collection:");

            palindromes.forEach(System.out::println);

        } catch (IOException e) {

            System.err.println(
                    "Error reading file: " + e.getMessage()
            );
        }
    }
}
