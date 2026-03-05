package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;
import java.util.List;

public class SequentialStrategy implements QuestionSelectionStrategy {

    private int currentIndex = 0;

    @Override
    public KnowledgeElement selectQuestion(List<KnowledgeElement> elements) {
        if (elements == null || elements.isEmpty()) {
            throw new IllegalArgumentException("Knowledge bank is empty");
        }

        KnowledgeElement element = elements.get(currentIndex);
        currentIndex = (currentIndex + 1) % elements.size();

        return element;
    }
}