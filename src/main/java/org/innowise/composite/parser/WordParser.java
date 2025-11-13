package org.innowise.composite.parser;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.innowise.composite.entity.ComponentType;
import org.innowise.composite.entity.TextComponent;
import org.innowise.composite.entity.TextLeaf;
import org.innowise.composite.util.Regex;


import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordParser extends AbstractTextParser {
    private static final Logger logger = LogManager.getLogger();

    @Override
    public TextComponent parse(String text) {
        Pattern pattern = Pattern.compile(Regex.WORD_REGEX);
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            String word = matcher.group();
            logger.debug("Распарсено слово: {}", word);
            return new TextLeaf(word, ComponentType.WORD);
        }
        if (nextParser != null) {
            return nextParser.parse(text);
        }
        return new TextLeaf(text, ComponentType.PUNCTUATION);
    }
}
