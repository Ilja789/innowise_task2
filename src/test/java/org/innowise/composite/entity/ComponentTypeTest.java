package org.innowise.composite.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ComponentTypeTest {

    @Test
    void testComponentTypeValues() {
        ComponentType[] types = ComponentType.values();

        assertEquals(6, types.length);
        assertArrayEquals(new ComponentType[]{
                ComponentType.TEXT,
                ComponentType.PARAGRAPH,
                ComponentType.SENTENCE,
                ComponentType.LEXEME,
                ComponentType.WORD,
                ComponentType.PUNCTUATION
        }, types);
    }

    @Test
    void testComponentTypeValueOf() {
        assertEquals(ComponentType.TEXT, ComponentType.valueOf("TEXT"));
        assertEquals(ComponentType.PARAGRAPH, ComponentType.valueOf("PARAGRAPH"));
        assertEquals(ComponentType.SENTENCE, ComponentType.valueOf("SENTENCE"));
    }
}
