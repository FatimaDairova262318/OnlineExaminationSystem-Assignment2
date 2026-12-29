import java.util.ArrayList;
import java.util.Objects;

// ===== Exam class =====
// Provides public operations over private data pools (data abstraction and encapsulation).
public class Exam {
    // ===== Fields =====
    // Private exam settings and ArrayLists form the data pool; callers use public methods.
    private String title = "Untitled exam";
    private int durationMinutes = 60;
    private int passingPercent = 50;
    private ArrayList<Question> questions = new ArrayList<Question>();
    private ArrayList<Candidate> candidates = new ArrayList<Candidate>();

    // Creates an exam with validated settings.
    public Exam(String title, int durationMinutes, int passingPercent) {
        setTitle(title);
        setDurationMinutes(durationMinutes);
        setPassingPercent(passingPercent);
    }

    // Creates an exam with default duration and passing threshold.
    public Exam(String title) { this(title, 60, 50); }

    // ===== Getters =====
    // Returns the exam title.
    public String getTitle() { return title; }
    // Returns the exam duration.
    public int getDurationMinutes() { return durationMinutes; }
    // Returns the passing threshold.
    public int getPassingPercent() { return passingPercent; }
    // Returns the number of stored questions.
    public int getQuestionCount() { return questions.size(); }
    // Returns a defensive copy of the question list.
    public ArrayList<Question> getQuestions() { return new ArrayList<Question>(questions); }
    // Returns a defensive copy of the candidate list.
    public ArrayList<Candidate> getCandidates() { return new ArrayList<Candidate>(candidates); }

    // Returns a question by index, or null when the index is invalid.
    public Question getQuestion(int index) {
        if (index < 0 || index >= questions.size()) return null;
        return questions.get(index);
    }

    // ===== Setters =====
    // These setters are final so constructors cannot call overridable subclass methods.
    public final void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Error: exam title cannot be empty.");
            return;
        }
        this.title = title;
    }

    // Validates and updates the exam duration.
    public final void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            System.out.println("Error: duration must be greater than 0. Value " + durationMinutes + " was rejected.");
            return;
        }
        this.durationMinutes = durationMinutes;
    }

    // Keeps the passing threshold within the 0–100 percent range.
    public final void setPassingPercent(int passingPercent) {
        if (passingPercent < 0 || passingPercent > 100) {
            System.out.println("Error: passing percent must be from 0 to 100. Value " + passingPercent + " was rejected.");
            return;
        }
        this.passingPercent = passingPercent;
    }

    // ===== Data pool operations =====
    // Adds a non-null question and rejects duplicates using equals().
    public void addQuestion(Question question) {
        if (question == null) {
            System.out.println("Error: question cannot be null.");
            return;
        }
        if (questions.contains(question)) {
            System.out.println("Duplicate question refused: " + question.getText());
            return;
        }
        questions.add(question);
    }

    // Registers a candidate and rejects duplicate e-mails using equals().
    public void registerCandidate(Candidate candidate) {
        if (candidate == null) {
            System.out.println("Error: candidate cannot be null.");
            return;
        }
        if (candidates.contains(candidate)) {
            System.out.println("Duplicate candidate refused: " + candidate.getEmail());
            return;
        }
        candidates.add(candidate);
    }

    // Checks each answer; polymorphism dynamically calls the correct question subtype method.
    public void checkAnswers(Candidate candidate, String[] answers) {
        if (candidate == null || answers == null) return;
        candidate.resetScore();
        for (int i = 0; i < questions.size(); i++) {
            if (i < answers.length && questions.get(i).isCorrect(answers[i])) {
                candidate.addPoints(questions.get(i).getPoints());
            }
        }
    }

    // Calculates the maximum possible score by summing question points.
    public int getMaxScore() {
        int sum = 0;
        for (Question question : questions) sum = sum + question.getPoints();
        return sum;
    }

    // Calculates a candidate percentage while safely handling an empty exam.
    public double getPercent(Candidate candidate) {
        int maxScore = getMaxScore();
        if (candidate == null || maxScore == 0) return 0;
        return candidate.getScore() * 100.0 / maxScore;
    }

    // Checks whether the candidate reached the exam passing threshold.
    public boolean isPassed(Candidate candidate) {
        return candidate != null && getPercent(candidate) >= passingPercent;
    }

    // ===== Searching =====
    // Finds one candidate by e-mail without regard to letter case.
    public Candidate findCandidateByEmail(String email) {
        if (email == null) return null;
        for (Candidate candidate : candidates) {
            if (candidate.getEmail().equalsIgnoreCase(email.trim())) return candidate;
        }
        return null;
    }

    // Finds questions whose text contains the supplied keyword.
    public ArrayList<Question> searchQuestions(String keyword) {
        ArrayList<Question> result = new ArrayList<Question>();
        if (keyword == null) return result;
        String search = keyword.trim().toLowerCase();
        for (Question question : questions) {
            if (question.getText().toLowerCase().contains(search)) result.add(question);
        }
        return result;
    }

    // Filters questions by their dynamically supplied type.
    public ArrayList<Question> getQuestionsByType(String type) {
        ArrayList<Question> result = new ArrayList<Question>();
        if (type == null) return result;
        for (Question question : questions) {
            if (question.getType().equalsIgnoreCase(type.trim())) result.add(question);
        }
        return result;
    }

    // ===== Filtering =====
    // Returns all candidates who passed the exam.
    public ArrayList<Candidate> getPassedCandidates() {
        ArrayList<Candidate> result = new ArrayList<Candidate>();
        for (Candidate candidate : candidates) {
            if (isPassed(candidate)) result.add(candidate);
        }
        return result;
    }

    // Returns questions worth at least the requested number of points.
    public ArrayList<Question> getQuestionsWithMinPoints(int minPoints) {
        ArrayList<Question> result = new ArrayList<Question>();
        for (Question question : questions) {
            if (question.getPoints() >= minPoints) result.add(question);
        }
        return result;
    }

    // Returns candidates whose scores meet the requested minimum.
    public ArrayList<Candidate> getCandidatesWithMinScore(int minScore) {
        ArrayList<Candidate> result = new ArrayList<Candidate>();
        for (Candidate candidate : candidates) {
            if (candidate.getScore() >= minScore) result.add(candidate);
        }
        return result;
    }

    // ===== Sorting (bubble sort) =====
    // Sorts candidates from highest score to lowest by swapping adjacent items.
    public void sortCandidatesByScore() {
        for (int i = 0; i < candidates.size() - 1; i++) {
            for (int j = 0; j < candidates.size() - 1 - i; j++) {
                if (candidates.get(j).getScore() < candidates.get(j + 1).getScore()) {
                    Candidate temp = candidates.get(j);
                    candidates.set(j, candidates.get(j + 1));
                    candidates.set(j + 1, temp);
                }
            }
        }
    }

    // Sorts candidates alphabetically by repeatedly swapping adjacent names.
    public void sortCandidatesByName() {
        for (int i = 0; i < candidates.size() - 1; i++) {
            for (int j = 0; j < candidates.size() - 1 - i; j++) {
                if (candidates.get(j).getFullName().compareToIgnoreCase(candidates.get(j + 1).getFullName()) > 0) {
                    Candidate temp = candidates.get(j);
                    candidates.set(j, candidates.get(j + 1));
                    candidates.set(j + 1, temp);
                }
            }
        }
    }

    // Sorts questions from lowest point value to highest using adjacent swaps.
    public void sortQuestionsByPoints() {
        for (int i = 0; i < questions.size() - 1; i++) {
            for (int j = 0; j < questions.size() - 1 - i; j++) {
                if (questions.get(j).getPoints() > questions.get(j + 1).getPoints()) {
                    Question temp = questions.get(j);
                    questions.set(j, questions.get(j + 1));
                    questions.set(j + 1, temp);
                }
            }
        }
    }

    // ===== Output methods =====
    // Prints all questions in their current order.
    public void printQuestions() {
        System.out.println("Questions of '" + title + "':");
        for (int i = 0; i < questions.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + questions.get(i));
        }
    }

    // Prints all candidates in their current order.
    public void printCandidates() {
        System.out.println("Candidates of '" + title + "':");
        for (Candidate candidate : candidates) System.out.println("  " + candidate);
    }

    // ===== Object methods =====
    // Returns a readable summary of the exam.
    @Override
    public String toString() {
        return "Exam{title='" + title + "', duration=" + durationMinutes + " min, passing="
                + passingPercent + "%, questions=" + questions.size() + ", candidates="
                + candidates.size() + ", maxScore=" + getMaxScore() + "}";
    }

    // Defines exam equality by title.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Exam exam = (Exam) o;
        return Objects.equals(title, exam.title);
    }

    // Equal exams have equal hash codes, as required by the equals/hashCode contract.
    @Override
    public int hashCode() { return Objects.hash(title); }
}
