package com.epam.assessment.knowledge.ui;

import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsoleUserInterface {

    private final Scanner scanner = new Scanner(System.in);

    public void print(String message) {
        System.out.println(message);
    }

    public String readInput() {
        return scanner.nextLine();
    }
}