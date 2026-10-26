
package com.shravya.systems.problem_patterns.hashing;

/**
 * Problem: Valid Anagram
 *
 * Category: Problem Patterns
 * Pattern used: Frequency Counting
 *
 * Time complexity: O(n)
 * Space complexity: O(1)
 * (Fixed-size array of 26 characters)
 *
 * Approach:
 * -- If the lengths differ, return false.
 * -- Create a frequency array for lowercase English letters.
 * -- Increment the count for each character in the first string.
 * -- Decrement the count for each character in the second string.
 * -- If any count is non-zero, the strings are not anagrams.
 *
 * Edge Cases:
 * -- Empty strings
 * -- Different lengths
 * -- Repeated characters
 * -- Single-character strings
 *
 * Assumption: Inputs contain only lowercase English letters (a-z).
 */
public class ValidAnagram {

    public boolean isAnagram(String s, String t) {
        if (s == null || t == null) {
            throw new IllegalArgumentException("Input strings must not be null");
        }

        if (s.length() != t.length()) {
            return false;
        }

        int[] frequency = new int[26];

        for (int i = 0; i < s.length(); i++) {
            frequency[s.charAt(i) - 'a']++;
            frequency[t.charAt(i) - 'a']--;
        }

        for (int count : frequency) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }
}
