package org.example.prompt3.pre_poboljsanja;


public class PalindromeMain {

    public static void main(String[] args) {

        String filePath = args.length > 0 ? args[0] : "text.txt";

        DocumentReader reader = new DocumentReader();
        TextProcessor processor = new TextProcessor();
        PalindromeChecker checker = new PalindromeChecker();
        PalindromeManager manager = new PalindromeManager();

        try {
            String text = reader.readFile(filePath);
            String[] words = processor.getWords(text);

            for (String word : words) {
                if (checker.isPalindrome(word)) {
                    manager.addPalindrome(word);
                }
            }

            System.out.println("Palindromes found: " + manager.getTotalOccurrences());
            System.out.println("Different palindromes: " + manager.countDifferent());

            manager.printAll();

        } catch (java.io.IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}


