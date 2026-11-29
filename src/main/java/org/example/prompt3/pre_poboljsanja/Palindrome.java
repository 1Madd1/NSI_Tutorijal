package org.example.prompt3.pre_poboljsanja;


public class Palindrome {

    private final String value;
    private int occurrences;

    public Palindrome(String value) {

        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException(
                    "Palindrome value cannot be null or empty."
            );
        }

        this.value = value;
        this.occurrences = 1;
    }

    public String getValue() {
        return value;
    }

    public int getOccurrences() {
        return occurrences;
    }

    public void increase() {
        occurrences++;
    }

    @Override
    public String toString() {
        return value + " (" + occurrences + ")";
    }
}



