package org.innowise.composite.parser;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.innowise.composite.entity.ComponentType;
import org.innowise.composite.entity.TextComponent;
import org.innowise.composite.entity.TextComposite;
import org.innowise.composite.util.Regex;


import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SentenceParser extends AbstractTextParser {
    private static final Logger logger = LogManager.getLogger();

    @Override
    public TextComponent parse(String text) {
        TextComposite paragraph = new TextComposite(ComponentType.PARAGRAPH);
        Pattern pattern = Pattern.compile(Regex.SENTENCE_REGEX);
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String sentenceText = matcher.group().trim();
            TextComposite sentence = new TextComposite(ComponentType.SENTENCE);
            TextComponent lexemeComponent = nextParser.parse(sentenceText);
            for (TextComponent lexeme : lexemeComponent.getChildren()) {
                sentence.add(lexeme);
            }
            paragraph.add(sentence);
        }

        logger.info("Распарсено {} предложений в абзаце", paragraph.getChildren().size());
        return paragraph;
    }
}
