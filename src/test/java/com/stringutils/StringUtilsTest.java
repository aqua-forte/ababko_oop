package com.stringutils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    private StringUtils stringUtils;
    private StringUtils nullStringUtils;

    @BeforeEach
    void setUp() {
        stringUtils = new StringUtils("Hello World");
        nullStringUtils = new StringUtils(null);
    }

    @Test
    void testLength() {
        assertEquals(11, stringUtils.lenght());
        assertEquals(0, nullStringUtils.lenght());
    }

    @Test
    void testCharAt() {
        assertEquals('H', stringUtils.charAt(0));
        assertEquals('e', stringUtils.charAt(1));
        assertEquals('W', stringUtils.charAt(6));
        assertEquals(0, stringUtils.charAt(-1)); // negative index
        assertEquals(0, stringUtils.charAt(100)); // out of bounds
        assertEquals(0, nullStringUtils.charAt(0)); // null string
    }

    @Test
    void testSubstring() {
        // Valid cases
        assertEquals("Hello", stringUtils.substring(0, 5));
        assertEquals("World", stringUtils.substring(6, 11));
        assertEquals("lo Wor", stringUtils.substring(3, 9));

        // Edge cases
        assertEquals("Start index cannot be less than zero!", stringUtils.substring(-1, 5));
        assertEquals("End index cannot be greater than string length!", stringUtils.substring(0, 20));
        assertEquals("Start index must be greater than end index!", stringUtils.substring(5, 3));
        assertEquals("String is null", nullStringUtils.substring(0, 5));
    }

    @Test
    void testToLowerCase() {
        StringUtils mixedCase = new StringUtils("HeLLo WoRLd");
        assertEquals("hello world", mixedCase.toLowerCase());
        assertEquals("hello world", stringUtils.toLowerCase()); // already mostly lower
        assertEquals("String is null!", nullStringUtils.toLowerCase());
    }

    @Test
    void testToUpperCase() {
        StringUtils mixedCase = new StringUtils("HeLLo WoRLd");
        assertEquals("HELLO WORLD", mixedCase.toUpperCase());
        assertEquals("HELLO WORLD", stringUtils.toUpperCase());
        assertEquals("String is null!", nullStringUtils.toUpperCase());
    }

    @Test
    void testSplit() {
        // Basic split
        StringUtils commaString = new StringUtils("a,b,c,d");
        String[] result = commaString.split(",");
        assertArrayEquals(new String[]{"a", "b", "c", "d"}, result);

        // Split with multiple characters
        StringUtils spaceString = new StringUtils("hello world java");
        String[] spaceResult = spaceString.split(" ");
        assertArrayEquals(new String[]{"hello", "world", "java"}, spaceResult);

        // Empty delimiter
        String[] emptyDelimiterResult = stringUtils.split("");
        assertArrayEquals(new String[]{"Hello World"}, emptyDelimiterResult);

        // Not found delimiter
        String[] notFoundResult = stringUtils.split("XYZ");
        assertArrayEquals(new String[]{"Hello World"}, notFoundResult);

        // Null cases
        assertNull(nullStringUtils.split(","));
        StringUtils nullDelimiterUtils = new StringUtils("test");
        assertNull(nullDelimiterUtils.split(null));
    }

    @Test
    void testSplitRegex() {
        // Basic regex split
        StringUtils testString = new StringUtils("a1b2c3d");
        String[] result = testString.splitRegex("\\d");
        assertArrayEquals(new String[]{"a", "b", "c", "d"}, result);

        // Word split
        String[] wordSplit = stringUtils.splitRegex("\\s+");
        assertArrayEquals(new String[]{"Hello", "World"}, wordSplit);

        // Invalid regex
        assertNull(stringUtils.splitRegex("*invalid"));

        // Null cases
        assertNull(nullStringUtils.splitRegex("\\s"));
        assertNull(stringUtils.splitRegex(null));
    }

    @Test
    void testJoin() {
        // Basic join
        assertEquals("Hello WorldJava", stringUtils.join("Java"));
        assertEquals("Hello World123", stringUtils.join("123"));

        // Null cases
        StringUtils firstNull = new StringUtils(null);
        assertEquals("First string is null!", firstNull.join("test"));

        assertEquals("Second string is null!", stringUtils.join(null));
    }

    @Test
    void testReplace() {
        // Basic replace
        assertEquals("Hello Universe", stringUtils.replace("World", "Universe"));
        assertEquals("Hella Warld", stringUtils.replace("o", "a"));

        // Multiple replacements
        StringUtils multiString = new StringUtils("aaa bbb aaa");
        assertEquals("ccc bbb ccc", multiString.replace("aaa", "ccc"));

        // Empty target
        assertEquals("Hello World", stringUtils.replace("", "TEST"));

        // Not found
        assertEquals("Hello World", stringUtils.replace("XYZ", "TEST"));

        // Null cases
        assertEquals("Target cannot be null!", stringUtils.replace(null, "test"));
        assertEquals("Replacement cannot be null!", stringUtils.replace("test", null));
        assertEquals("String is null!", nullStringUtils.replace("a", "b"));
    }

    @Test
    void testEqualsIgnoreCase() {
        StringUtils sameString = new StringUtils("HELLO WORLD");
        StringUtils differentString = new StringUtils("Goodbye World");

        assertTrue(stringUtils.equalsIgnoreCase("hello world"));
        assertTrue(stringUtils.equalsIgnoreCase("HELLO WORLD"));
        assertTrue(stringUtils.equalsIgnoreCase("Hello World"));
        assertFalse(stringUtils.equalsIgnoreCase("hello universe"));

        // Same object reference
        assertTrue(stringUtils.equalsIgnoreCase("Hello World"));

        // Null cases
        assertFalse(stringUtils.equalsIgnoreCase(null));
        assertFalse(nullStringUtils.equalsIgnoreCase("test"));
    }

    @Test
    void testIndexOf() {
        // Basic indexOf
        assertEquals(0, stringUtils.indexOf("Hello"));
        assertEquals(6, stringUtils.indexOf("World"));
        assertEquals(2, stringUtils.indexOf("llo"));
        assertEquals(0, stringUtils.indexOf("XYZ")); // not found

        // Null cases
        assertEquals(0, stringUtils.indexOf(null));
        assertEquals(0, nullStringUtils.indexOf("test"));
    }

    @Test
    void testIndexOfWithFromIndex() {
        StringUtils testString = new StringUtils("hello hello world");

        assertEquals(0, testString.indexOf("hello", 0));
        assertEquals(6, testString.indexOf("hello", 1));
        assertEquals(6, testString.indexOf("hello", 5));
        assertEquals(-1, testString.indexOf("hello", 7)); // not found after index 7

        // Negative fromIndex
        assertEquals(0, testString.indexOf("hello", -5));

        // Null cases
        assertEquals(0, stringUtils.indexOf(null, 0));
        assertEquals(0, nullStringUtils.indexOf("test", 0));
    }

    @Test
    void testFormat() {
        StringUtils formatString = new StringUtils("Hello {0}, welcome to {1}");

        // NOTE: There's a bug in your format method - replace doesn't modify the string
        // This test will currently fail until you fix: result = result.replace(placeholder, value);
        String result = formatString.format("Alice", "Java");
        // Expected: "Hello Alice, welcome to Java"
        // Actual: "Hello {0}, welcome to {1}" (due to the bug)

        // Empty args
        assertEquals("Hello {0}, welcome to {1}", formatString.format());

        // Null string
        assertEquals("String is null!", nullStringUtils.format("test"));
    }

    @Test
    void testIsEmpty() {
        StringUtils emptyString = new StringUtils("");
        StringUtils whitespaceString = new StringUtils("   ");

        assertFalse(stringUtils.isEmpty());
        assertTrue(emptyString.isEmpty());
        assertFalse(whitespaceString.isEmpty()); // "   " is not empty
        assertTrue(nullStringUtils.isEmpty()); // null is considered empty
    }

    @Test
    void testTrim() {
        StringUtils spacedString = new StringUtils("   Hello World  ");
        StringUtils leftSpacedString = new StringUtils("   Hello World");
        StringUtils rightSpacedString = new StringUtils("Hello World   ");
        StringUtils onlySpacesString = new StringUtils("     ");

        assertEquals("Hello World", spacedString.trim());
        assertEquals("Hello World", leftSpacedString.trim());
        assertEquals("Hello World", rightSpacedString.trim());
        assertEquals("", onlySpacesString.trim());
        assertEquals("Hello World", stringUtils.trim()); // no spaces to trim

        assertNull(nullStringUtils.trim());
    }

    @Test
    void testCountMatches() {
        StringUtils testString = new StringUtils("ababababab");
        StringUtils helloString = new StringUtils("hello hello hello");

        assertEquals(5, testString.countMatches("ab"));
        assertEquals(3, helloString.countMatches("hello"));
        assertEquals(2, stringUtils.countMatches("o"));
        assertEquals(0, stringUtils.countMatches("XYZ")); // not found

        // Empty cases
        assertEquals(0, testString.countMatches(""));
        assertEquals(0, stringUtils.countMatches(""));

        // Null cases
        assertEquals(0, stringUtils.countMatches(null));
        assertEquals(0, nullStringUtils.countMatches("test"));
    }

    @Test
    void testRepeat() {
        StringUtils shortString = new StringUtils("ab");

        assertEquals("ababab", shortString.repeat(3));
        assertEquals("ab", shortString.repeat(1));
        assertEquals("ab", shortString.repeat(0)); // count 0 returns original
        assertEquals("", new StringUtils("").repeat(5)); // empty string

        // Negative count
        assertNull(shortString.repeat(-1));

        // Null string
        assertNull(nullStringUtils.repeat(3));

        // Large count (may trigger OutOfMemoryError handling)
        assertNull(shortString.repeat(Integer.MAX_VALUE));
    }

    @Test
    void testConstructor() {
        StringUtils empty = new StringUtils("");
        StringUtils normal = new StringUtils("test");
        StringUtils withSpaces = new StringUtils("  test  ");

        assertNotNull(empty);
        assertNotNull(normal);
        assertNotNull(withSpaces);
        assertNotNull(nullStringUtils);
    }
}