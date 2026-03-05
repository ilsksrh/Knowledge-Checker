package com.epam.assessment.knowledge.logic.strategies;

import com.epam.assessment.knowledge.model.KnowledgeElement;

import java.util.*;
import java.util.stream.Collectors;

public class AdaptiveStrategy implements QuestionSelectionStrategy {

    private final Random random = new Random();

    @Override
    public KnowledgeElement selectQuestion(List<KnowledgeElement> elements) {

        if (elements == null || elements.isEmpty()) {
            throw new IllegalArgumentException("Knowledge bank is empty");
        }

        Map<KnowledgeElement, Integer> weights = new HashMap<>();

        for (KnowledgeElement element : elements) {
            int weight = calculateWeight(element);
            weights.put(element, weight);
        }

        List<KnowledgeElement> sorted = weights.entrySet()
                .stream()
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        List<KnowledgeElement> top;

        if (sorted.size() <= 5) {
            top = sorted;
        } else {
            top = sorted.subList(0, 5);
        }

        return top.get(random.nextInt(top.size()));
    }

    private int calculateWeight(KnowledgeElement element) {

        int weight = 0;

        List<Boolean> history = element.getHistory();

        if (history != null && !history.isEmpty()) {

            int start = Math.max(history.size() - 2, 0);

            for (int i = start; i < history.size(); i++) {

                if (Boolean.FALSE.equals(history.get(i))) {
                    weight += 2;
                } else {
                    weight -= 1;
                }
            }
        }

        if (element.getLastAsked() == null) {
            weight += 1;
        }

        return weight;
    }
}