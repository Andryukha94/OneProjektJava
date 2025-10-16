package org.example.helper;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringHelperTest {

    @Test
    void testReverseString_NormalCase() {
        String input = "J@va the be$t1123";
        String expected = "t@eb eht av$J1123";
        String actual = org.example.helper.StringHelper.reverseString(input);
        assertEquals(expected, actual);
    }

    @Test
    void testReverseString_OnlyLetters() {
        assertEquals("fedcba", StringHelper.reverseString("abcdef"));
    }

    @Test
    void testReverseString_OnlySymbols() {
        assertEquals("123@#$", StringHelper.reverseString("123@#$"));
    }

    @Test
    void testReverseString_EmptyString() {
        assertEquals("", StringHelper.reverseString(""));
    }

    @Test
    void testReverseString_NullString() {
        assertEquals("", StringHelper.reverseString(null));
    }

    @Test
    void testReverseString_MixedCharacters() {
        assertEquals("c*b$a", StringHelper.reverseString("a*b$c"));
    }
}
