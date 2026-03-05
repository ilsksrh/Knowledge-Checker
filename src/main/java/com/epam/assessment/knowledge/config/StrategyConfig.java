package com.epam.assessment.knowledge.config;

import com.epam.assessment.knowledge.logic.strategies.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:application.properties")
public class StrategyConfig {

    @Value("${question.selection.strategy}")
    private String strategy;

    @Value("${fixedstrategy.questionIndex:0}")
    private int fixedIndex;

    @Bean
    public QuestionSelectionStrategy questionSelectionStrategy() {

        return switch (strategy) {
            case "FIXED" -> new FixedStrategy(fixedIndex);
            case "SEQUENTIAL" -> new SequentialStrategy();
            case "RANDOM" -> new RandomStrategy();
            case "ADAPTIVE" -> new AdaptiveStrategy();
            default -> throw new IllegalArgumentException("Unknown strategy: " + strategy);
        };
    }
}