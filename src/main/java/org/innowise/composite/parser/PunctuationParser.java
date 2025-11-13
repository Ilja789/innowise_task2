package org.innowise.composite.parser;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.innowise.composite.entity.ComponentType;
import org.innowise.composite.entity.TextComponent;
import org.innowise.composite.entity.TextLeaf;
import org.innowise.composite.util.Regex;


import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PunctuationParser extends AbstractTextParser {
    private static final Logger logger = LogManager.getLogger();

    @Override
    public TextComponent parse(String text) {
        Pattern pattern = Pattern.compile(Regex.PUNCTUATION_REGEX);
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            String punct = matcher.group();
            logger.debug("Распарсена пунктуация: {}", punct);
            return new TextLeaf(punct, ComponentType.PUNCTUATION);
        }
        return new TextLeaf(text, ComponentType.WORD);
    }
}
