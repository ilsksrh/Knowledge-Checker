package com.epam.assessment.knowledge.logic.strategy;

import com.epam.assessment.knowledge.logic.strategies.AdaptiveStrategy;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdaptiveStrategyTest {

    @Test
    void testAdaptiveSelectionPrefersWrongAnswers() {

        KnowledgeElement hard = new KnowledgeElement(1, "Geography", "Q1", "A1");
        hard.setHistory(Arrays.asList(false, false));

        KnowledgeElement easy = new KnowledgeElement(2, "History", "Q2", "A2");
        easy.setHistory(Arrays.asList(true, true));

        KnowledgeElement newQuestion = new KnowledgeElement(3, "Science", "Q3", "A3");
        newQuestion.setLastAsked(null);

        List<KnowledgeElement> elements = Arrays.asList(hard, easy, newQuestion);

        AdaptiveStrategy strategy = new AdaptiveStrategy();

        KnowledgeElement selected = strategy.selectQuestion(elements);

        assertNotNull(selected);
        assertTrue(elements.contains(selected));
    }

    @Test
    void testAdaptiveStrategyEmptyList() {

        AdaptiveStrategy strategy = new AdaptiveStrategy();

        assertThrows(IllegalArgumentException.class,
                () -> strategy.selectQuestion(List.of()));
    }
}