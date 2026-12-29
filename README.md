# Online Examination System — Assignment 2

## Project description
A Java console application for managing an online examination. It stores open, multiple-choice, and true/false questions, registers candidates, checks answers, calculates scores, and demonstrates searching, filtering, sorting, encapsulation, inheritance, polymorphism, and object-method overriding.

## Class hierarchy
```text
Question
├── MultipleChoiceQuestion
└── TrueFalseQuestion

Candidate
Exam (contains ArrayList<Question> and ArrayList<Candidate>)
Main (demonstrates the application)
```

## Requirements
- **Data abstraction:** Exam exposes public operations while hiding its internal lists.
- **Data pool:** ArrayList<Question> and ArrayList<Candidate> store objects.
- **Searching:** findCandidateByEmail() and searchQuestions().
- **Filtering:** getQuestionsByType(), getPassedCandidates(), getQuestionsWithMinPoints(), getCandidatesWithMinScore().
- **Sorting:** manual bubble sort by candidate score, candidate name, and question points.
- **Encapsulation:** private fields, validated setters, and defensive copies.
- **Inheritance:** MultipleChoiceQuestion and TrueFalseQuestion extend Question.
- **Polymorphism:** Exam stores Question references and calls overridden methods.
- **Object methods:** toString(), equals(), and hashCode() are overridden in all six classes.

## Run in IntelliJ IDEA
1. Open this repository as a project.
2. Set Project SDK to JDK 21 or newer.
3. Keep the six Java files in the src folder and in the default package.
4. Run Main.java.

The project uses basic Java constructs only: no Stream API, lambdas, or interfaces.
