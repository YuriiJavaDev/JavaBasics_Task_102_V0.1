package com.yurii.pavlenko;

import java.util.Arrays;

/**
 * LetterCounter: Calculates frequency of specific characters.
 * Implements a frequency array approach to count occurrences
 * of letters 'a', 'b', and 'c' within a character sequence.
 */
public class LetterCounter {
    public static void main(String[] args) {
        // Initial array of letters to count
        char[] letters = {'a', 'b', 'c', 'a', 'b', 'a'};

        // Counter array: index 0 for 'a', 1 for 'b', 2 for 'c'
        int[] counts = new int[3];

        // Iterate through the sequence and increment the corresponding counter
        for (char letter : letters) {
            if (letter == 'a') {
                counts[0]++;
            } else if (letter == 'b') {
                counts[1]++;
            } else if (letter == 'c') {
                counts[2]++;
            }
        }

        // Output the resulting counts
        System.out.println(Arrays.toString(counts));
    }
}