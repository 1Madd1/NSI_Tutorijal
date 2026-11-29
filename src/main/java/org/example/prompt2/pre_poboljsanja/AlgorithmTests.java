package org.example.prompt2.pre_poboljsanja;


import java.util.Arrays;

public class AlgorithmTests {

    // ALGORITAM 1: Pronalaženje najvećeg broja
    public static int findMax(int[] numbers) {

        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        return max;
    }


    // ALGORITAM 2: Pronalaženje najmanjeg broja
    public static int findMin(int[] numbers) {

        int min = numbers[0];

        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        return min;
    }


    // ALGORITAM 3: Sortiranje brojeva
    public static int[] sortNumbers(int[] numbers) {

        int[] sorted = numbers.clone();

        for (int i = 0; i < sorted.length; i++) {

            for (int j = 0; j < sorted.length - 1; j++) {

                if (sorted[j] > sorted[j + 1]) {

                    int temp = sorted[j];

                    sorted[j] = sorted[j + 1];

                    sorted[j + 1] = temp;
                }
            }
        }

        return sorted;
    }

    public static int calculateSum(int[] numbers) {

        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        return sum;

    }


    // TEST 1: Testiranje najvećeg broja
    public static void testFindMax() {

        int[] numbers = {5, 10, 2, 30, 15};

        int expected = 30;

        int actual = findMax(numbers);

        assertEquals(expected, actual, "Find Max Test");
    }


    // TEST 2: Testiranje najmanjeg broja
    public static void testFindMin() {

        int[] numbers = {5, 10, 2, 30, 15};

        int expected = 2;

        int actual = findMin(numbers);

        assertEquals(expected, actual, "Find Min Test");
    }


    // TEST 3: Testiranje sortiranja
    public static void testSortNumbers() {

        int[] numbers = {5, 10, 2, 30, 15};

        int[] expected = {2, 5, 10, 15, 30};

        int[] actual = sortNumbers(numbers);

        if (Arrays.equals(actual, expected)) {
            System.out.println("TEST SORT: PASSED");
        } else {
            System.out.println("TEST SORT: FAILED");
        }
    }

    public static void testCalculateSum() {

        int[] numbers = {5, 10, 2, 30, 15};

        int expected = 62;

        int actual = calculateSum(numbers);

        assertEquals(expected, actual, "Calculate Sum Test");

    }

    public static void testCalculateNegativeSum() {

        int[] numbers = {-5, -10, -15};

        int expected = -30;

        int actual = calculateSum(numbers);

        assertEquals(expected, actual, "Negative Sum Test");
    }

    public static void testCalculateSumOfOneNumber() {

        int[] numbers = {100};
        int expected = 100;

        int actual = calculateSum(numbers);

        assertEquals(expected, actual, "Calculate Sum of One Number Test");

    }

    public static void testCalculateEmptyArray() {

        int[] numbers = {};
        int expected = 0;

        int actual = calculateSum(numbers);

        assertEquals(expected, actual, "Calculate Empty Array Test");

    }

    public static void assertEquals(int expected, int actual, String testName) {

        if (expected == actual) {
            System.out.println(testName + ": PASSED");
        } else {
            System.out.println(testName + ": FAILED");
            System.out.println("Expected: " + expected);
            System.out.println("Actual: " + actual);
        }
    }


    // GLAVNA METODA
    public static void main(String[] args) {

        testFindMax();

        testFindMin();

        testSortNumbers();

        testCalculateSum();

        testCalculateNegativeSum();

        testCalculateSumOfOneNumber();

        testCalculateEmptyArray();
    }
}


