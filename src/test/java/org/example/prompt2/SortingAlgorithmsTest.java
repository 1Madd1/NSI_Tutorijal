package org.example.prompt2;


import org.example.prompt2.posle_poboljsanja.BubbleSort;
import org.example.prompt2.posle_poboljsanja.InsertionSort;
import org.example.prompt2.posle_poboljsanja.SelectionSort;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.function.Consumer;

class SortingAlgorithmsTest {

    // 1. Test podaci
    static Stream<Arguments> sortingTestData() {

        return Stream.of(
                Arguments.of(
                        new int[]{5, 2, 8, 1, 3},
                        new int[]{1, 2, 3, 5, 8}
                ),
                Arguments.of(
                        new int[]{1, 2, 3, 4, 5},
                        new int[]{1, 2, 3, 4, 5}
                ),
                Arguments.of(
                        new int[]{5, 4, 3, 2, 1},
                        new int[]{1, 2, 3, 4, 5}
                ),
                Arguments.of(
                        new int[]{},
                        new int[]{}
                ),
                Arguments.of(
                        new int[]{7},
                        new int[]{7}
                ),
                Arguments.of(
                        new int[]{4, 2, 4, 1, 2},
                        new int[]{1, 2, 2, 4, 4}
                ),
                Arguments.of(
                        new int[]{-5, 3, -1, 0, 2},
                        new int[]{-5, -1, 0, 2, 3}
                ),
                Arguments.of(
                        new int[]{5, 5, 5, 5},
                        new int[]{5, 5, 5, 5}
                ),
                Arguments.of(
                        new int[]{
                                Integer.MAX_VALUE,
                                0,
                                Integer.MIN_VALUE
                        },
                        new int[]{
                                Integer.MIN_VALUE,
                                0,
                                Integer.MAX_VALUE
                        }
                )
        );
    }

    // 2. Algoritmi sortiranja
    static Stream<Arguments> sortingAlgorithms() {

        return Stream.of(
                Arguments.of(
                        "Bubble Sort",
                        (Consumer<int[]>) BubbleSort::sort
                ),
                Arguments.of(
                        "Selection Sort",
                        (Consumer<int[]>) SelectionSort::sort
                ),
                Arguments.of(
                        "Insertion Sort",
                        (Consumer<int[]>) InsertionSort::sort
                )
        );
    }

    // 3. Kombinovanje algoritama i test podataka
    static Stream<Arguments> sortingTestCases() {

        return sortingAlgorithms().flatMap(algorithm -> {

            Object[] algorithmData = algorithm.get();

            return sortingTestData().map(testData -> {

                Object[] data = testData.get();

                return Arguments.of(
                        algorithmData[0],
                        algorithmData[1],
                        data[0],
                        data[1]
                );
            });
        });
    }

    // 4. Zajednička test metoda
    @ParameterizedTest(
            name = "{0} | Test scenario {index}"
    )
    @MethodSource("sortingTestCases")
    void testSortingAlgorithms(
            String algorithmName,
            Consumer<int[]> sorter,
            int[] input,
            int[] expected
    ) {

        // Arrange
        int[] actual = input.clone();

        // Act
        sorter.accept(actual);

        // Assert
        assertArrayEquals(
                expected,
                actual,
                algorithmName + " failed"
        );
    }


    @ParameterizedTest(name = "{0} - modifies original array")
    @MethodSource("sortingAlgorithms")
    void testAlgorithmsModifyOriginalArray(
            String algorithmName,
            Consumer<int[]> sorter
    ) {

        // Arrange
        int[] input = {5, 3, 1};
        int[] originalReference = input;

        // Act
        sorter.accept(input);

        // Assert
        assertArrayEquals(
                new int[]{1, 3, 5},
                input
        );

        assertSame(
                originalReference,
                input,
                "Algorithm should modify the original array"
        );
    }


    @ParameterizedTest(name = "{0} - large array")
    @MethodSource("sortingAlgorithms")
    void testAlgorithmsWithLargeArray(
            String algorithmName,
            Consumer<int[]> sorter
    ) {

        // Arrange
        int[] input = new int[10_000];

        java.util.Random random = new java.util.Random(42);

        for (int i = 0; i < input.length; i++) {
            input[i] = random.nextInt(100_000) - 50_000;
        }

        int[] expected = input.clone();

        java.util.Arrays.sort(expected);

        // Act
        sorter.accept(input);

        // Assert
        assertArrayEquals(expected, input);
    }


}
