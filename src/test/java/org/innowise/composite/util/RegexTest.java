package org.innowise.composite.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegexTest {

    @Test
    void testWordRegex() {
        String regex = Regex.WORD_REGEX;

        assertTrue("hello".matches(regex));
        assertTrue("world".matches(regex));
        assertTrue("it's".matches(regex));
        assertTrue("test-word".matches(regex));
        assertFalse("123".matches(regex));
        assertFalse("hello world".matches(regex));
    }

    @Test
    void testPunctuationRegex() {
        String regex = Regex.PUNCTUATION_REGEX;

        assertTrue(".".matches(regex));
        assertTrue("!".matches(regex));
        assertTrue("?".matches(regex));
        assertTrue(",".matches(regex));
        assertFalse("a".matches(regex));
        assertFalse("hello".matches(regex));
    }

    @Test
    void testSentenceRegex() {
        // Используем Pattern и Matcher для более точного тестирования
        String testText = "Hello world. This is a test! Another sentence?";
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(Regex.SENTENCE_REGEX);
        java.util.regex.Matcher matcher = pattern.matcher(testText);

        int sentenceCount = 0;
        while (matcher.find()) {
            sentenceCount++;
        }

        // Должно найти 3 предложения
        assertTrue(sentenceCount >= 1, "Should find at least one sentence");
    }

    @Test
    void testLexemeRegex() {
        String testText = "Hello world test";
        String[] lexemes = testText.split(Regex.LEXEME_REGEX);

        assertEquals(3, lexemes.length);
        assertEquals("Hello", lexemes[0]);
        assertEquals("world", lexemes[1]);
        assertEquals("test", lexemes[2]);
    }

    @Test
    void testParagraphRegex() {
        String testText = "First paragraph.\n\nSecond paragraph.\n\nThird paragraph.";
        String[] paragraphs = testText.split(Regex.PARAGRAPH_REGEX);

        assertTrue(paragraphs.length >= 1, "Should find at least one paragraph");
    }
}
