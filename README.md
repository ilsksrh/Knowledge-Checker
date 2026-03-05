# Knowledge Checker

Knowledge Checker is a console-based Java application that allows users to test their general knowledge across different topics.

The application loads a knowledge base from a JSON file, asks questions to the user, checks the answers, and tracks the user's performance over time.

## Features

- Console-based quiz application
- Multiple question selection strategies
- Tracks answer history for each question
- Saves results back to JSON file
- Displays performance statistics by topic

## Question Selection Strategies

The application supports multiple strategies for selecting questions:

**Fixed Strategy**
- Always returns the same question
- Useful for testing

**Sequential Strategy**
- Returns questions in the order they appear in the dataset

**Random Strategy**
- Selects a random question from the knowledge bank

**Adaptive Strategy**
- Selects questions based on user performance
- Questions answered incorrectly have higher probability of appearing again

### Adaptive Weight Calculation

Weight is calculated using:

**History weight**
- incorrect answer → +2
- correct answer → -1
- only the last 2 answers are considered

**Time weight**
- if a question has never been asked → +1

The final weight determines the probability of the question being selected.

## Data Format

Questions are stored in a JSON file.

Example:

```json lines
{
  "id": 1,
  "category": "Geography",
  "question": "What is the capital of Germany?",
  "answer": "Berlin"
}

if a question has already been asked additional fields are stored
{
  "id": 1,
  "category": "Geography",
  "question": "What is the capital of Germany?",
  "answer": "Berlin",
  "lastAsked": "2026-02-13T13:51:58",
  "history": [false, true]
}
```

## Running the Application

Run the main class:
com.epam.assessment.knowledge.Main
The application will start asking questions in the console.

To exit the application type:
/exit

## Configuration

Application configuration is stored in application.properties.

Example:

data.file=data/knowledge.json
fixedstrategy.questionIndex=1
question.selection.strategy=ADAPTIVE

Available strategies:
- FIXED
- SEQUENTIAL
- RANDOM
- ADAPTIVE

**Example Output**

Welcome to the Knowledge Bank Application!
Total questions in the knowledge bank: 25

Question: What is the capital of Germany?
Your answer:
Berlin

Correct! Well done.