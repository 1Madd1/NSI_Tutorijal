
package org.example.prompt3.posle_poboljsanja.processor;

import java.util.Locale;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;

public class TextProcessor {

    public String[] getWords(String text) {

        Objects.requireNonNull(text, "Text cannot be null");

        String normalized = text.toLowerCase(Locale.ROOT);

        List<String> words = new ArrayList<>();

        StringBuilder currentWord = new StringBuilder();

        normalized.codePoints().forEach(codePoint -> {

            int type = Character.getType(codePoint);

            boolean isLetterOrDigit =
                    Character.isLetterOrDigit(codePoint);

            boolean isCombiningMark =
                    type == Character.NON_SPACING_MARK
                            || type == Character.COMBINING_SPACING_MARK
                            || type == Character.ENCLOSING_MARK;

            if (isLetterOrDigit || isCombiningMark) {

                currentWord.appendCodePoint(codePoint);

            } else if (!currentWord.isEmpty()) {

                words.add(currentWord.toString());
                currentWord.setLength(0);
            }
        });

        if (!currentWord.isEmpty()) {
            words.add(currentWord.toString());
        }

        return words.toArray(new String[0]);
    }
}
