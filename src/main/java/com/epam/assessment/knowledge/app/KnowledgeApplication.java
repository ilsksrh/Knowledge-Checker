package com.epam.assessment.knowledge.app;

import com.epam.assessment.knowledge.logic.strategies.QuestionSelectionStrategy;
import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import com.epam.assessment.knowledge.persistence.KnowledgeBankPersistence;
import com.epam.assessment.knowledge.ui.ConsoleUserInterface;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;

@Component
public class KnowledgeApplication {

    private final KnowledgeBankPersistence persistence;
    private final QuestionSelectionStrategy strategy;
    private final ConsoleUserInterface ui;

    public KnowledgeApplication(KnowledgeBankPersistence persistence,
                                QuestionSelectionStrategy strategy,
                                ConsoleUserInterface ui) {
        this.persistence = persistence;
        this.strategy = strategy;
        this.ui = ui;
    }

    public void run() {

        KnowledgeBank bank = persistence.load();
        List<KnowledgeElement> elements = bank.getElements();

        printWelcome(elements);

        Map<String, int[]> stats = new HashMap<>();

        while (true) {

            KnowledgeElement element = strategy.selectQuestion(elements);

            ui.print("Question: " + element.getQuestion());
            ui.print("Your answer:");

            String answer = ui.readInput();

            if ("/exit".equalsIgnoreCase(answer)) {
                break;
            }

            boolean correct = element.getAnswer().trim().equalsIgnoreCase(answer.trim());

            if (correct) {
                ui.print("Correct! Well done.");
            } else {
                ui.print("Incorrect. The correct answer is: " + element.getAnswer());
            }

            updateHistory(element, correct);
            updateStats(stats, element.getTopic(), correct);
        }

        printStatistics(stats);
        persistence.save(bank);
    }

    private void updateHistory(KnowledgeElement element, boolean correct) {

        if (element.getHistory() == null) {
            element.setHistory(new ArrayList<>());
        }

        element.getHistory().add(correct);
        element.setLastAsked(LocalDateTime.now());
    }

    private void updateStats(Map<String, int[]> stats, String topic, boolean correct) {

        stats.putIfAbsent(topic, new int[]{0,0});

        int[] values = stats.get(topic);

        values[0]++;

        if (correct) {
            values[1]++;
        }
    }

    private void printWelcome(List<KnowledgeElement> elements) {

        Set<String> topics = new LinkedHashSet<>();

        for (KnowledgeElement e : elements) {
            topics.add(e.getTopic());
        }

        ui.print("Welcome to the Knowledge Bank Application!");
        ui.print("This application will test your knowledge on the following topics: "
                + String.join(", ", topics));
        ui.print("Total questions in the knowledge bank: " + elements.size());
        ui.print("If you want to exit, type '/exit' as your answer.");
        ui.print("");
    }

    private void printStatistics(Map<String, int[]> stats) {

        ui.print("Your performance:");

        for (Map.Entry<String, int[]> entry : stats.entrySet()) {

            String topic = entry.getKey();
            int asked = entry.getValue()[0];
            int correct = entry.getValue()[1];

            int percentage = (int) Math.round((correct * 100.0) / asked);

            ui.print(topic + " - Asked: " + asked +
                    ", Correct: " + correct +
                    ", Percentage: " + percentage + "%");
        }
    }
}