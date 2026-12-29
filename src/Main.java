import java.util.ArrayList;

// ===== Main class =====
// Demonstrates every required feature of the Online Examination System.
public class Main {
    // Runs the sample exam and demonstrates inheritance, polymorphism, data operations, and object methods.
    public static void main(String[] args) {
        // ===== Creating questions and inheritance =====
        System.out.println("========== 1. CREATING QUESTIONS (INHERITANCE) ==========");
        Question q1 = new Question("Which keyword creates a new object?", "new", 2);
        Question q2 = new Question("What is the default value of an int field?", "0");
        Question q3 = new Question("Which method is the entry point of a Java program?", "main", 2);
        Question q4 = new MultipleChoiceQuestion("Which keyword creates an object?", "B", 3,
                new String[]{"A) class", "B) new", "C) this", "D) void"});
        Question q5 = new MultipleChoiceQuestion("Which keyword refers to the current object?", "C", 2,
                new String[]{"A) super", "B) static", "C) this", "D) final"});
        Question q6 = new TrueFalseQuestion("Java supports inheritance between classes.", true, 2);
        Question q7 = new TrueFalseQuestion("A private field can be accessed directly from every class.", false, 1);
        System.out.println(q1);
        System.out.println(q2);
        System.out.println(q3);
        System.out.println(q4);
        System.out.println(q5);
        System.out.println(q6);
        System.out.println(q7);

        // ===== Polymorphism and dynamic binding =====
        System.out.println();
        System.out.println("========== 2. POLYMORPHISM ==========");
        Question polymorphicQuestion = new MultipleChoiceQuestion("Which keyword creates an object?", "B", 3,
                new String[]{"A) class", "B) new", "C) this", "D) void"});
        System.out.println("Question variable contains: " + polymorphicQuestion.getType());
        System.out.println("Answer B is correct: " + polymorphicQuestion.isCorrect("b"));

        // ===== Exam creation and data pool =====
        System.out.println();
        System.out.println("========== 3. CREATING EXAM AND ADDING QUESTIONS ==========");
        Exam exam = new Exam("Java Basics Exam", 90, 60);
        exam.addQuestion(q1);
        exam.addQuestion(q2);
        exam.addQuestion(q3);
        exam.addQuestion(q4);
        exam.addQuestion(q5);
        exam.addQuestion(q6);
        exam.addQuestion(q7);
        exam.addQuestion(new Question("Which keyword creates a new object?", "new", 2));
        System.out.println(exam);
        exam.printQuestions();
        System.out.println("Polymorphic loop: actual subclass methods are called for each Question object.");
        for (Question question : exam.getQuestions()) {
            System.out.println(question.getType() + " | sample answer check: " + question.isCorrect("B"));
        }

        // ===== Candidate registration =====
        System.out.println();
        System.out.println("========== 4. REGISTERING CANDIDATES ==========");
        Candidate c1 = new Candidate("Aigerim Sadykova", "aigerim@astanait.edu.kz");
        Candidate c2 = new Candidate("Timur Bekov", "timur@astanait.edu.kz");
        Candidate c3 = new Candidate("Dana Nurlanova", "dana@astanait.edu.kz");
        Candidate c4 = new Candidate("Arman Kenzhe", "arman@astanait.edu.kz");
        Candidate c5 = new Candidate("Madina Omarova", "madina@astanait.edu.kz");
        exam.registerCandidate(c1);
        exam.registerCandidate(c2);
        exam.registerCandidate(c3);
        exam.registerCandidate(c4);
        exam.registerCandidate(c5);
        exam.registerCandidate(new Candidate("Another Aigerim", "aigerim@astanait.edu.kz"));
        exam.printCandidates();

        // ===== Taking the exam =====
        System.out.println();
        System.out.println("========== 5. TAKING THE EXAM ==========");
        String[][] allAnswers = {
                {"new", "0", "main", "B", "C", "true", "false"},
                {"new", "0", "main", "B", "A", "true", "true"},
                {"class", "0", "main", "B", "C", "true", "false"},
                {"new", "null", "start", "A", "C", "false", "false"},
                {"new", "0", "main", "B", "C", "true", "false"}
        };
        Candidate[] candidateArray = {c1, c2, c3, c4, c5};
        for (int i = 0; i < candidateArray.length; i++) {
            exam.checkAnswers(candidateArray[i], allAnswers[i]);
            String result = exam.isPassed(candidateArray[i]) ? "PASSED" : "FAILED";
            System.out.printf("%s: %d/%d points (%.2f%%) -> %s%n", candidateArray[i].getFullName(),
                    candidateArray[i].getScore(), exam.getMaxScore(), exam.getPercent(candidateArray[i]), result);
        }

        // ===== Searching =====
        System.out.println();
        System.out.println("========== 6. SEARCHING ==========");
        Candidate found = exam.findCandidateByEmail("timur@astanait.edu.kz");
        System.out.println("Found by e-mail: " + found);
        System.out.println("Missing e-mail result: " + exam.findCandidateByEmail("missing@astanait.edu.kz"));
        System.out.println("Questions containing 'keyword':");
        for (Question question : exam.searchQuestions("keyword")) System.out.println("  " + question);

        // ===== Filtering =====
        System.out.println();
        System.out.println("========== 7. FILTERING ==========");
        System.out.println("Passed candidates:");
        for (Candidate candidate : exam.getPassedCandidates()) System.out.println("  " + candidate);
        System.out.println("Multiple-choice questions:");
        for (Question question : exam.getQuestionsByType("Multiple choice")) System.out.println("  " + question);
        System.out.println("Questions worth at least 2 points:");
        for (Question question : exam.getQuestionsWithMinPoints(2)) System.out.println("  " + question);

        // ===== Sorting =====
        System.out.println();
        System.out.println("========== 8. SORTING ==========");
        System.out.println("Candidates before score sorting:");
        exam.printCandidates();
        exam.sortCandidatesByScore();
        System.out.println("Candidates by score (highest first):");
        exam.printCandidates();
        exam.sortCandidatesByName();
        System.out.println("Candidates by name:");
        exam.printCandidates();
        System.out.println("Questions before points sorting:");
        exam.printQuestions();
        exam.sortQuestionsByPoints();
        System.out.println("Questions by points (lowest first):");
        exam.printQuestions();

        // ===== equals and hashCode contract =====
        System.out.println();
        System.out.println("========== 9. EQUALS() AND HASHCODE() ==========");
        Candidate candidateCopy = new Candidate("Aigerim Sadykova", "aigerim@astanait.edu.kz", 99);
        System.out.println("c1 == candidateCopy: " + (c1 == candidateCopy));
        System.out.println("c1.equals(candidateCopy): " + c1.equals(candidateCopy));
        System.out.println("Hash codes are equal: " + (c1.hashCode() == candidateCopy.hashCode()));
        Candidate differentCandidate = new Candidate("Aigerim Sadykova", "other@astanait.edu.kz");
        System.out.println("c1.equals(differentCandidate): " + c1.equals(differentCandidate));
        Question openCopy = new Question("Which keyword creates a new object?", "new", 8);
        System.out.println("q1 == openCopy: " + (q1 == openCopy));
        System.out.println("q1.equals(openCopy): " + q1.equals(openCopy));

        // ===== Encapsulation and data abstraction =====
        System.out.println();
        System.out.println("========== 10. ENCAPSULATION ==========");
        q1.setPoints(0);
        c1.setEmail("invalid-email");
        exam.setDurationMinutes(-5);
        ArrayList<Question> questionCopy = exam.getQuestions();
        int originalCount = exam.getQuestionCount();
        questionCopy.remove(0);
        System.out.println("Questions in exam after removing from returned copy: " + exam.getQuestionCount());
        System.out.println("Original question count was: " + originalCount);
        System.out.println("Exam duration remains: " + exam.getDurationMinutes());
        System.out.println("First question points remain: " + q1.getPoints());
    }
}
