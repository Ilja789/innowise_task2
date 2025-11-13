package org.innowise.composite.reader;

import org.innowise.composite.exception.TextException;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class TextReaderTest {

    @Test
    void testReadFileSuccess() throws TextException, IOException {
        TextReader reader = new TextReader();

        // Создаем временный файл для теста
        Path tempFile = Files.createTempFile("test", ".txt");
        Files.writeString(tempFile, "Test content for reading");

        String content = reader.readFile(tempFile.toString());

        assertNotNull(content);
        assertEquals("Test content for reading", content);

        // Удаляем временный файл
        Files.deleteIfExists(tempFile);
    }

    @Test
    void testReadFileNotFound() {
        TextReader reader = new TextReader();

        assertThrows(TextException.class,
                () -> reader.readFile("nonexistent_file_12345.txt"));
    }

    @Test
    void testReadFileWithEmptyContent() throws TextException, IOException {
        TextReader reader = new TextReader();

        Path tempFile = Files.createTempFile("empty", ".txt");
        Files.writeString(tempFile, "");

        String content = reader.readFile(tempFile.toString());

        assertNotNull(content);
        assertTrue(content.isEmpty());

        Files.deleteIfExists(tempFile);
    }
}
