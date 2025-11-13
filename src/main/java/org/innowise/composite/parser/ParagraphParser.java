package org.innowise.composite.parser;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.innowise.composite.entity.ComponentType;
import org.innowise.composite.entity.TextComponent;
import org.innowise.composite.entity.TextComposite;

public class ParagraphParser extends AbstractTextParser {
    private static final Logger logger = LogManager.getLogger();

    @Override
    public TextComponent parse(String text) {
        TextComposite textComposite = new TextComposite(ComponentType.TEXT);

        // Разделяем на абзацы по пустым строкам
        String[] paragraphs = text.split("\\r?\\n\\s*\\r?\\n");

        for (String paragraphText : paragraphs) {
            if (!paragraphText.trim().isEmpty()) {
                TextComponent paragraphComponent = nextParser.parse(paragraphText.trim());
                textComposite.add(paragraphComponent);
            }
        }

        logger.info("Распарсено {} абзацев", textComposite.getChildren().size());
        return textComposite;
    }
}

