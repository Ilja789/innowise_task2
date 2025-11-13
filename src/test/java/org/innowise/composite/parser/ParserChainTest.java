package org.innowise.composite.parser;

import org.innowise.composite.entity.TextComponent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParserChainTest {

    @Test
    void testParserChainIntegration() {
        AbstractTextParser parser = buildTestParserChain();
        String testText = "Hello world. This is test.";

        TextComponent result = parser.parse(testText);

        assertNotNull(result);
        assertFalse(result.getChildren().isEmpty());
    }

    @Test
    void testWordParser() {
        WordParser parser = new WordParser();
        TextComponent result = parser.parse("Hello");

        assertNotNull(result);
        assertEquals("Hello", result.toPlainText());
    }

    @Test
    void testPunctuationParser() {
        PunctuationParser parser = new PunctuationParser();
        TextComponent result = parser.parse(".");

        assertNotNull(result);
        assertEquals(".", result.toPlainText());
    }

    @Test
    void testLexemeParserWithSpaces() {
        LexemeParser parser = new LexemeParser();
        parser.setNext(new WordParser());

        TextComponent result = parser.parse("Hello world");

        assertNotNull(result);
        assertEquals(2, result.getChildren().size()); // Две лексемы
    }

    private AbstractTextParser buildTestParserChain() {
        PunctuationParser punctuationParser = new PunctuationParser();
        WordParser wordParser = new WordParser();
        wordParser.setNext(punctuationParser);

        LexemeParser lexemeParser = new LexemeParser();
        lexemeParser.setNext(wordParser);

        SentenceParser sentenceParser = new SentenceParser();
        sentenceParser.setNext(lexemeParser);

        ParagraphParser paragraphParser = new ParagraphParser();
        paragraphParser.setNext(sentenceParser);

        return paragraphParser;
    }
}
