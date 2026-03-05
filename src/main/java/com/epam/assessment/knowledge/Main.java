package com.epam.assessment.knowledge;

import com.epam.assessment.knowledge.app.KnowledgeApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.epam.assessment.knowledge");

        KnowledgeApplication app = context.getBean(KnowledgeApplication.class);

        app.run();
    }
}