import java.util.ArrayList;
import java.util.Objects;

/**
 * Exam provides operations for questions and candidates.
 * Main uses only public methods; internal ArrayList storage could be changed
 * without changing Main. Equal objects must always have equal hash codes.
 */
public class Exam {
    private String title = "Untitled exam";
    private int durationMinutes = 60;
    private int passingPercent = 50;
    private ArrayList<Question> questions = new ArrayList<Question>();
    private ArrayList<Candidate> candidates = new ArrayList<Candidate>();

    public Exam(String title, int durationMinutes, int passingPercent) {
        setTitle(title);
        setDurationMinutes(durationMinutes);
        setPassingPercent(passingPercent);
    }

    public Exam(String title) { this(title, 60, 50); }

    public String getTitle() { return title; }
    public int getDurationMinutes() { return durationMinutes; }
    public int getPassingPercent() { return passingPercent; }
    public int getQuestionCount() { return questions.size(); }
    public ArrayList<Question> getQuestions() { return new ArrayList<Question>(questions); }
    public ArrayList<Candidate> getCandidates() { return new ArrayList<Candidate>(candidates); }

    public Question getQuestion(int index) {
        if (index < 0 || index >= questions.size()) return null;
        return questions.get(index);
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Error: exam title cannot be empty.");
            return;
        }
        this.title = title;
    }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            System.out.println("Error: duration must be greater than 0. Value " + durationMinutes + " was rejected.");
            return;
        }
        this.durationMinutes = durationMinutes;
    }

    public void setPassingPercent(int passingPercent) {
        if (passingPercent < 0 || passingPercent > 100) {
            System.out.println("Error: passing percent must be from 0 to 100. Value " + passingPercent + " was rejected.");
            return;
        }
        this.passingPercent = passingPercent;
    }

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

    public void checkAnswers(Candidate candidate, String[] answers) {
        if (candidate == null || answers == null) return;
        candidate.resetScore();
        for (int i = 0; i < questions.size(); i++) {
            if (i < answers.length && questions.get(i).isCorrect(answers[i])) {
                candidate.addPoints(questions.get(i).getPoints());
            }
        }
    }

    public int getMaxScore() {
        int sum = 0;
        for (Question question : questions) sum = sum + question.getPoints();
        return sum;
    }

    public double getPercent(Candidate candidate) {
        int maxScore = getMaxScore();
        if (candidate == null || maxScore == 0) return 0;
        return candidate.getScore() * 100.0 / maxScore;
    }

    public boolean isPassed(Candidate candidate) {
        return candidate != null && getPercent(candidate) >= passingPercent;
    }

    public Candidate findCandidateByEmail(String email) {
        if (email == null) return null;
        for (Candidate candidate : candidates) {
            if (candidate.getEmail().equalsIgnoreCase(email.trim())) return candidate;
        }
        return null;
    }

    public ArrayList<Question> searchQuestions(String keyword) {
        ArrayList<Question> result = new ArrayList<Question>();
        if (keyword == null) return result;
        String search = keyword.trim().toLowerCase();
        for (Question question : questions) {
            if (question.getText().toLowerCase().contains(search)) result.add(question);
        }
        return result;
    }

    public ArrayList<Question> getQuestionsByType(String type) {
        ArrayList<Question> result = new ArrayList<Question>();
        if (type == null) return result;
        for (Question question : questions) {
            if (question.getType().equalsIgnoreCase(type.trim())) result.add(question);
        }
        return result;
    }

    public ArrayList<Candidate> getPassedCandidates() {
        ArrayList<Candidate> result = new ArrayList<Candidate>();
        for (Candidate candidate : candidates) {
            if (isPassed(candidate)) result.add(candidate);
        }
        return result;
    }

    public ArrayList<Question> getQuestionsWithMinPoints(int minPoints) {
        ArrayList<Question> result = new ArrayList<Question>();
        for (Question question : questions) {
            if (question.getPoints() >= minPoints) result.add(question);
        }
        return result;
    }

    public ArrayList<Candidate> getCandidatesWithMinScore(int minScore) {
        ArrayList<Candidate> result = new ArrayList<Candidate>();
        for (Candidate candidate : candidates) {
            if (candidate.getScore() >= minScore) result.add(candidate);
        }
        return result;
    }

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

    public void printQuestions() {
        System.out.println("Questions of '" + title + "':");
        for (int i = 0; i < questions.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + questions.get(i));
        }
    }

    public void printCandidates() {
        System.out.println("Candidates of '" + title + "':");
        for (Candidate candidate : candidates) System.out.println("  " + candidate);
    }

    @Override
    public String toString() {
        return "Exam{title='" + title + "', duration=" + durationMinutes + " min, passing="
                + passingPercent + "%, questions=" + questions.size() + ", candidates="
                + candidates.size() + ", maxScore=" + getMaxScore() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Exam exam = (Exam) o;
        return Objects.equals(title, exam.title);
    }

    @Override
    public int hashCode() { return Objects.hash(title); }
}
