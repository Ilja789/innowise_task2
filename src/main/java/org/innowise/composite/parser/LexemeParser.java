package org.innowise.composite.parser;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.innowise.composite.entity.ComponentType;
import org.innowise.composite.entity.TextComponent;
import org.innowise.composite.entity.TextComposite;
import org.innowise.composite.util.Regex;



public class LexemeParser extends AbstractTextParser {
    private static final Logger logger = LogManager.getLogger();

    @Override
    public TextComponent parse(String text) {
        TextComposite lexeme = new TextComposite(ComponentType.LEXEME);
        String[] parts = text.split(Regex.LEXEME_REGEX);

        for (String part : parts) {
            if (part.isBlank()) continue;
            TextComponent lexemeComponent = nextParser.parse(part.trim());
            lexeme.add(lexemeComponent);
        }

        logger.info("Распарсено {} лексем в предложении", lexeme.getChildren().size());
        return lexeme;
    }
}

