package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;

import java.util.List;
import java.util.Random;

public class RandomStrategy implements QuestionSelectionStrategy {

    private final Random random = new Random();

    @Override
    public KnowledgeElement selectQuestion(List<KnowledgeElement> elements) {
        if (elements == null || elements.isEmpty()) {
            throw new IllegalArgumentException("Knowledge bank is empty");
        }

        int index = random.nextInt(elements.size());
        return elements.get(index);
    }
}