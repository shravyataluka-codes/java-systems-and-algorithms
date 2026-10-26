package com.shravya.systems.problem_patterns.hashing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidAnagramTest {

    @Test
    void normalCase() {
        ValidAnagram obj = new ValidAnagram();

        String s = "listen";
        String t = "silent";

        boolean result = obj.isAnagram(s, t);

        assertTrue(result);
    }

    @Test
    void notAnagram() {
        ValidAnagram obj = new ValidAnagram();

        String s = "hello";
        String t = "world";

        boolean result = obj.isAnagram(s, t);

        assertFalse(result);
    }

    @Test
    void differentLength() {
        ValidAnagram obj = new ValidAnagram();

        String s = "abc";
        String t = "ab";

        boolean result = obj.isAnagram(s, t);

        assertFalse(result);
    }

    @Test
    void duplicates() {
        ValidAnagram obj = new ValidAnagram();

        String s = "aabbcc";
        String t = "ccbbaa";

        boolean result = obj.isAnagram(s, t);

        assertTrue(result);
    }

    @Test
    void frequencyMismatch() {
        ValidAnagram obj = new ValidAnagram();

        String s = "aabb";
        String t = "abbb";

        boolean result = obj.isAnagram(s, t);

        assertFalse(result);
    }

    @Test
    void emptyStrings() {
        ValidAnagram obj = new ValidAnagram();

        String s = "";
        String t = "";

        boolean result = obj.isAnagram(s, t);

        assertTrue(result);
    }

    @Test
    void singleCharacter() {
        ValidAnagram obj = new ValidAnagram();

        String s = "a";
        String t = "b";

        boolean result = obj.isAnagram(s, t);

        assertFalse(result);
    }
}