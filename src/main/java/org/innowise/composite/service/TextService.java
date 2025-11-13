package org.innowise.composite.service;



import org.innowise.composite.entity.TextComponent;
import org.innowise.composite.exception.TextException;

import java.util.List;

public interface TextService {
    int findMaxSentencesWithSameWords(TextComponent text) throws TextException;
    List<TextComponent> sortSentencesByLexemeCount(TextComponent text) throws TextException;
    TextComponent swapFirstAndLastLexemeInSentences(TextComponent text) throws TextException;
}
