package org.innowise.composite.reader;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.innowise.composite.exception.TextException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;


public class TextReader {
    private static final Logger logger = LogManager.getLogger();

    public String readFile(String filePath) throws TextException {
        try {
            String content = Files.readString(Paths.get(filePath));
            logger.info("Файл успешно прочитан: {}", filePath);
            return content;
        } catch (IOException e) {
            logger.error("Ошибка чтения файла: {}", filePath, e);
            throw new TextException("Ошибка чтения файла: " + filePath, e);
        }
    }
}
