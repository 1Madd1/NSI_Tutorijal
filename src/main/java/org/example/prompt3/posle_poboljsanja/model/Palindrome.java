package org.example.prompt3.posle_poboljsanja.model;

import java.util.Objects;

public final class Palindrome {

    private final String value;
    private final int occurrences;

    public Palindrome(String value, int occurrences) {

        Objects.requireNonNull(
                value,
                "Palindrome value cannot be null"
        );

        if (value.isEmpty()) {
            throw new IllegalArgumentException(
                    "Palindrome value cannot be empty"
            );
        }

        if (occurrences < 1) {
            throw new IllegalArgumentException(
                    "Occurrences must be at least 1"
            );
        }

        this.value = value;
        this.occurrences = occurrences;
    }

    public String getValue() {
        return value;
    }

    public int getOccurrences() {
        return occurrences;
    }

    @Override
    public String toString() {
        return value + " (" + occurrences + ")";
    }
}

