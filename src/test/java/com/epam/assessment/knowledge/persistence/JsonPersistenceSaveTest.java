package com.epam.assessment.knowledge.persistence;

import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonPersistenceSaveTest {

    @Test
    void testSaveCreatesFile() {

        String filePath = "test_data/test_save.json";

        JsonPersistence persistence = new JsonPersistence(filePath);

        KnowledgeElement element = new KnowledgeElement(1, "Geography",
                "What is the capital of Germany?", "Berlin");

        element.setLastAsked(LocalDateTime.now());
        element.setHistory(List.of(true, false));

        KnowledgeBank bank = new KnowledgeBank(List.of(element));

        persistence.save(bank);

        File file = new File(filePath);

        assertTrue(file.exists());
    }
}