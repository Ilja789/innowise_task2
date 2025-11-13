package org.innowise.composite.service;

import org.innowise.composite.entity.ComponentType;
import org.innowise.composite.entity.TextComponent;
import org.innowise.composite.entity.TextComposite;
import org.innowise.composite.entity.TextLeaf;
import org.innowise.composite.exception.TextException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TextServiceImplTest {
    private final TextService textService = new TextServiceImpl();

    @Test
    void testFindMaxSentencesWithSameWords() throws TextException {
        TextComposite text = createTestText();
        int result = textService.findMaxSentencesWithSameWords(text);

        assertEquals(2, result); // Два предложения с одинаковыми словами
    }

    @Test
    void testSortSentencesByLexemeCount() throws TextException {
        TextComposite text = createTestText();
        List<TextComponent> sorted = textService.sortSentencesByLexemeCount(text);

        assertFalse(sorted.isEmpty());
        // Проверяем что отсортировано по возрастанию количества лексем
        for (int i = 0; i < sorted.size() - 1; i++) {
            assertTrue(sorted.get(i).getChildren().size() <= sorted.get(i + 1).getChildren().size());
        }
    }

    @Test
    void testSwapFirstAndLastLexeme() throws TextException {
        TextComposite text = createTestText();
        TextComponent result = textService.swapFirstAndLastLexemeInSentences(text);

        assertNotNull(result);
        // Проверяем что структура сохранилась
        assertEquals(ComponentType.TEXT, result.getType());
    }

    @Test
    void testEmptyText() throws TextException {
        TextComposite emptyText = new TextComposite(ComponentType.TEXT);

        assertEquals(0, textService.findMaxSentencesWithSameWords(emptyText));
        assertTrue(textService.sortSentencesByLexemeCount(emptyText).isEmpty());

        TextComponent swapped = textService.swapFirstAndLastLexemeInSentences(emptyText);
        assertNotNull(swapped);
        assertTrue(swapped.getChildren().isEmpty());
    }

    private TextComposite createTestText() {
        TextComposite text = new TextComposite(ComponentType.TEXT);
        TextComposite paragraph = new TextComposite(ComponentType.PARAGRAPH);

        // Первое предложение
        TextComposite sentence1 = new TextComposite(ComponentType.SENTENCE);
        TextComposite lexeme1 = new TextComposite(ComponentType.LEXEME);
        lexeme1.add(new TextLeaf("Hello", ComponentType.WORD));
        sentence1.add(lexeme1);

        // Второе предложение (такие же слова)
        TextComposite sentence2 = new TextComposite(ComponentType.SENTENCE);
        TextComposite lexeme2 = new TextComposite(ComponentType.LEXEME);
        lexeme2.add(new TextLeaf("Hello", ComponentType.WORD));
        sentence2.add(lexeme2);

        // Третье предложение (другие слова)
        TextComposite sentence3 = new TextComposite(ComponentType.SENTENCE);
        TextComposite lexeme3 = new TextComposite(ComponentType.LEXEME);
        lexeme3.add(new TextLeaf("World", ComponentType.WORD));
        sentence3.add(lexeme3);

        paragraph.add(sentence1);
        paragraph.add(sentence2);
        paragraph.add(sentence3);
        text.add(paragraph);

        return text;
    }
}
