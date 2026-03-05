package com.epam.assessment.knowledge.logic.strategy;

import com.epam.assessment.knowledge.logic.strategies.RandomStrategy;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RandomStrategyTest {

    @Test
    void testRandomSelectionReturnsElement() {

        List<KnowledgeElement> elements = Arrays.asList(
                new KnowledgeElement(1, "Geography", "Q1", "A1"),
                new KnowledgeElement(2, "History", "Q2", "A2")
        );

        RandomStrategy strategy = new RandomStrategy();

        KnowledgeElement result = strategy.selectQuestion(elements);

        assertNotNull(result);
        assertTrue(elements.contains(result));
    }

    @Test
    void testRandomSelectionEmptyList() {

        RandomStrategy strategy = new RandomStrategy();

        assertThrows(IllegalArgumentException.class,
                () -> strategy.selectQuestion(Collections.emptyList()));
    }
}