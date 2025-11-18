package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringToolkitTest {

    //return valid string
    @Test
    void reverse_validString_returnsReversed(){
        assertEquals("uoiea", StringToolkit.reverse("aeiou"));
    }

    //return null
    @Test
    void reverse_nullString_returnsNull(){
        assertNull(StringToolkit.reverse(null));
    }

    //count vowels
    @Test
    void countVowels_quantityVowels_countsCorrectly(){
        assertEquals(4, StringToolkit.countVowels("Leticia"));
    }

    //return 0 word with no vowels
    @Test
    void countVowels_noVowels_counts0(){
        assertEquals(0,StringToolkit.countVowels("Crypt"));
    }

    //returns false anagram are different
    @Test
    void isAnagram_invalidAnagram_returnFalse(){
        assertFalse(StringToolkit.isAnagram("George Brown College.", "George Brown Polytechnic!"));
    }

    //return true valid anagram
    @Test
    void isAnagram_validAnagram_returnsTrue(){
        assertTrue(StringToolkit.isAnagram("thing", "night"));
    }

    @Test
    void isAnagram_null_returnsFalse(){
        assertFalse(StringToolkit.isAnagram(null, "George Brown"));
    }
}
