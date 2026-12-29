# Assignment 2 — Defense Guide

## Short presentation
My project is an Online Examination System. It stores questions and candidates in an Exam object. There are three question types: open, multiple-choice, and true/false. MultipleChoiceQuestion and TrueFalseQuestion inherit from Question and override methods such as isCorrect() and getType(). Exam keeps its data in private ArrayLists and provides public methods to add, search, filter, and sort data. Sorting is implemented manually with bubble sort. The classes override toString(), equals(), and hashCode(). Main demonstrates the functionality with sample data.

## Key concepts
- **Abstraction:** Main works with Exam's public methods instead of accessing its internal lists.
- **Encapsulation:** fields are private; setters validate input; collection and array getters return copies.
- **Inheritance:** two specialized question classes extend Question.
- **Polymorphism:** a Question reference can store a subclass object; overridden methods are selected at runtime.
- **Data pool:** Exam stores questions and candidates in ArrayLists.
- **Searching:** findCandidateByEmail() and searchQuestions().
- **Filtering:** getQuestionsByType(), getPassedCandidates(), getQuestionsWithMinPoints(), getCandidatesWithMinScore().
- **Sorting:** bubble sort compares adjacent items and swaps them when they are in the wrong order.
- **equals/hashCode:** equal candidates share an e-mail; equal questions share the same class, text, and correct answer. Equal objects return equal hash codes.

## Likely defense questions
1. What is encapsulation? Keeping fields private and controlling access through methods.
2. What is inheritance? A subclass reuses and extends a superclass.
3. What is polymorphism? A superclass reference can point to a subclass object and call its overridden methods.
4. Why use ArrayList? It can grow dynamically as objects are added.
5. What is a defensive copy? A separate copy that prevents external code from changing internal data.
6. How does searching differ from filtering? Searching finds a match; filtering selects all items satisfying a condition.
7. How does bubble sort work? It compares adjacent elements and swaps them if they are out of order.
8. Why override equals() and hashCode()? To define logical equality and preserve the Java contract that equal objects have equal hash codes.
9. Why does contains() detect duplicates? ArrayList.contains() uses equals().
10. Why avoid streams and lambdas? The assignment restricts the solution to covered language features.

## Suggested live changes
- Change the passing threshold in Main from 60 to 70.
- Add another Question object and include its answer in each candidate's answer array.
- Change the comparison in sortCandidatesByScore() to sort ascending instead of descending.
- Add a new filter method to select candidates with a minimum score.
