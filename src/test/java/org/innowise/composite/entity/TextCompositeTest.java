package org.innowise.composite.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextCompositeTest {

    @Test
    void testTextCompositeCreation() {
        TextComposite composite = new TextComposite(ComponentType.PARAGRAPH);

        assertNotNull(composite);
        assertEquals(ComponentType.PARAGRAPH, composite.getType());
        assertTrue(composite.getChildren().isEmpty());
    }

    @Test
    void testAddAndRemoveComponents() {
        TextComposite composite = new TextComposite(ComponentType.SENTENCE);
        TextLeaf leaf = new TextLeaf("word", ComponentType.WORD);

        composite.add(leaf);
        assertEquals(1, composite.getChildren().size());
        assertEquals(leaf, composite.getChildren().get(0));

        composite.remove(leaf);
        assertTrue(composite.getChildren().isEmpty());
    }

    @Test
    void testToPlainTextForParagraph() {
        TextComposite paragraph = new TextComposite(ComponentType.PARAGRAPH);
        TextComposite sentence = new TextComposite(ComponentType.SENTENCE);
        TextLeaf word = new TextLeaf("Hello", ComponentType.WORD);

        sentence.add(word);
        paragraph.add(sentence);

        String result = paragraph.toPlainText();
        assertTrue(result.contains("Hello"));
    }

    @Test
    void testToPlainTextForSentence() {
        TextComposite sentence = new TextComposite(ComponentType.SENTENCE);
        TextLeaf word1 = new TextLeaf("Hello", ComponentType.WORD);
        TextLeaf word2 = new TextLeaf("world", ComponentType.WORD);

        sentence.add(word1);
        sentence.add(word2);

        String result = sentence.toPlainText();
        // Проверяем что оба слова присутствуют, не проверяя точный формат
        assertTrue(result.contains("Hello"));
        assertTrue(result.contains("world"));
    }

    @Test
    void testLeafCannotAddOrRemove() {
        TextLeaf leaf = new TextLeaf("test", ComponentType.WORD);

        assertThrows(UnsupportedOperationException.class,
                () -> leaf.add(new TextLeaf("child", ComponentType.WORD)));
        assertThrows(UnsupportedOperationException.class,
                () -> leaf.remove(new TextLeaf("child", ComponentType.WORD)));
        assertTrue(leaf.getChildren().isEmpty());
    }

    @Test
    void testToPlainTextWithMultipleSentences() {
        TextComposite paragraph = new TextComposite(ComponentType.PARAGRAPH);

        TextComposite sentence1 = new TextComposite(ComponentType.SENTENCE);
        sentence1.add(new TextLeaf("First", ComponentType.WORD));

        TextComposite sentence2 = new TextComposite(ComponentType.SENTENCE);
        sentence2.add(new TextLeaf("Second", ComponentType.WORD));

        paragraph.add(sentence1);
        paragraph.add(sentence2);

        String result = paragraph.toPlainText();
        assertTrue(result.contains("First"));
        assertTrue(result.contains("Second"));
    }
}
