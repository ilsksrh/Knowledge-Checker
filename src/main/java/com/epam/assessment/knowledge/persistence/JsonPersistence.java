package com.epam.assessment.knowledge.persistence;

import com.epam.assessment.knowledge.model.KnowledgeBank;
import com.epam.assessment.knowledge.model.KnowledgeElement;
import com.epam.assessment.knowledge.persistence.dto.KnowledgeElementDto;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class JsonPersistence implements KnowledgeBankPersistence {

    private final String dataFilePath;
    private final ObjectMapper objectMapper;

    public JsonPersistence(@Value("${data.file}") String dataFilePath) {
        this.dataFilePath = dataFilePath;
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public KnowledgeBank load() {
        try {
            File file = new File(dataFilePath);

            List<KnowledgeElementDto> dtos =
                    objectMapper.readValue(file, new TypeReference<List<KnowledgeElementDto>>() {});

            List<KnowledgeElement> elements = new ArrayList<>();

            for (KnowledgeElementDto dto : dtos) {

                KnowledgeElement element = new KnowledgeElement();
                element.setId(dto.getId());
                element.setTopic(dto.getCategory());
                element.setQuestion(dto.getQuestion());
                element.setAnswer(dto.getAnswer());

                if (dto.getLastAsked() != null) {
                    element.setLastAsked(LocalDateTime.parse(dto.getLastAsked()));
                }

                if (dto.getHistory() != null) {
                    element.setHistory(new ArrayList<>(dto.getHistory()));
                } else {
                    element.setHistory(new ArrayList<>());
                }

                elements.add(element);
            }

            return new KnowledgeBank(elements);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load knowledge bank", e);
        }
    }

    @Override
    public void save(KnowledgeBank knowledgeBank) {
        try {

            List<KnowledgeElementDto> dtos = new ArrayList<>();

            for (KnowledgeElement element : knowledgeBank.getElements()) {

                KnowledgeElementDto dto = new KnowledgeElementDto();

                dto.setId(element.getId());
                dto.setCategory(element.getTopic());
                dto.setQuestion(element.getQuestion());
                dto.setAnswer(element.getAnswer());

                if (element.getLastAsked() != null) {
                    dto.setLastAsked(element.getLastAsked().toString());
                }

                dto.setHistory(element.getHistory());

                dtos.add(dto);
            }

            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(dataFilePath), dtos);

        } catch (Exception e) {
            throw new RuntimeException("Failed to save knowledge bank", e);
        }
    }
}