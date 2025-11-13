package org.innowise.composite.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextLeafTest {

    @Test
    void testTextLeafCreation() {
        TextLeaf leaf = new TextLeaf("Hello", ComponentType.WORD);

        assertNotNull(leaf);
        assertEquals("Hello", leaf.toPlainText());
        assertEquals(ComponentType.WORD, leaf.getType());
    }

    @Test
    void testTextLeafToString() {
        TextLeaf leaf = new TextLeaf("test", ComponentType.WORD);

        assertEquals("test", leaf.toString());
    }

    @Test
    void testPunctuationLeaf() {
        TextLeaf punctuation = new TextLeaf(".", ComponentType.PUNCTUATION);

        assertEquals(".", punctuation.toPlainText());
        assertEquals(ComponentType.PUNCTUATION, punctuation.getType());
    }
}
