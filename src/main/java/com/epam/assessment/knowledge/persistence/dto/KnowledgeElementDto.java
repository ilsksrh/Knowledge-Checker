package com.epam.assessment.knowledge.persistence.dto;

import lombok.Data;
import java.util.List;

@Data
public class KnowledgeElementDto {

    private int id;
    private String category;
    private String question;
    private String answer;
    private String lastAsked;
    private List<Boolean> history;
}