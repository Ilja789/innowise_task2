package org.innowise.composite;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.innowise.composite.entity.TextComponent;
import org.innowise.composite.exception.TextException;
import org.innowise.composite.parser.*;
import org.innowise.composite.reader.TextReader;
import org.innowise.composite.service.TextService;
import org.innowise.composite.service.TextServiceImpl;



public class Main {
    private static final Logger logger = LogManager.getLogger();

    public static void main(String[] args) {
        try {
            TextReader reader = new TextReader();
            String text = reader.readFile("src/main/resources/task.txt");

            // Chain of Responsibility
            AbstractTextParser parser = buildParserChain();
            TextComponent parsedText = parser.parse(text);

            logger.info("Original text restored:\n{}", parsedText.toPlainText());

            TextService service = new TextServiceImpl();

            // Task 1
            int maxSame = service.findMaxSentencesWithSameWords(parsedText);
            System.out.println("1. Max sentences with same words: " + maxSame);

            // Task 2
            var sorted = service.sortSentencesByLexemeCount(parsedText);
            System.out.println("\n2. Sentences sorted by lexeme count:");
            sorted.forEach(s -> System.out.println("  [" + s.getChildren().size() + "] " + s.toPlainText()));

            // Task 3
            TextComponent swapped = service.swapFirstAndLastLexemeInSentences(parsedText);
            System.out.println("\n3. After swapping first and last lexeme:");
            System.out.println(swapped.toPlainText());

        } catch (TextException e) {
            logger.error("Application error", e);
        }
    }

    private static AbstractTextParser buildParserChain() {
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
