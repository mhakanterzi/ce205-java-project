package com.valarmorghulis.music;

import java.util.ArrayList;
import java.util.List;

/**
 * @class KMPAlgorithm
 * @brief Implements the Knuth-Morris-Pratt (KMP) algorithm for substring search.
 *
 * @details The KMP algorithm efficiently searches for all occurrences of a pattern
 * within a given text using a precomputed Longest Prefix Suffix (LPS) table.
 */
public class KMPAlgorithm {

    /**
     * @brief Computes the Longest Prefix Suffix (LPS) array for the given pattern.
     *
     * @details The LPS array is used by the KMP algorithm to avoid unnecessary comparisons
     * during the search process.
     *
     * @param pattern The pattern for which to compute the LPS array.
     * @return An array representing the LPS values for each character in the pattern.
     */
    private int[] computeLPSArray(String pattern) {
        int length = 0; // Length of the previous longest prefix suffix
        int i = 1; // Current position in the pattern
        int M = pattern.length();
        int[] lps = new int[M];
        lps[0] = 0; // LPS value for the first character is always 0

        while (i < M) {
            if (pattern.charAt(i) == pattern.charAt(length)) {
                length++;
                lps[i] = length;
                i++;
            } else {
                if (length != 0) {
                    length = lps[length - 1];
                    // Do not increment i here
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }

    /**
     * @brief Performs the KMP search algorithm to find occurrences of a pattern in a text.
     *
     * @param text The text in which to search for the pattern.
     * @param pattern The pattern to search for.
     * @return A list of starting indices where the pattern is found in the text.
     */
    public List<Integer> KMPSearch(String text, String pattern) {
        List<Integer> result = new ArrayList<>();
        int N = text.length();
        int M = pattern.length();

        if (M == 0) {
            return result; // No result for an empty pattern
        }

        int[] lps = computeLPSArray(pattern);

        int i = 0; // Index for text
        int j = 0; // Index for pattern

        while (i < N) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            if (j == M) {
                result.add(i - j); // Add the starting index of the match
                j = lps[j - 1];
            } else if (i < N && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return result;
    }
}
