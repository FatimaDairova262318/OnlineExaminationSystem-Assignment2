import java.util.Objects;

// ===== Question class =====
// Represents a basic open-ended question and provides common behavior for subclasses.
public class Question {
    // ===== Fields =====
    // Private fields protect question data from direct outside changes (encapsulation).
    private String text = "No text";
    private String correctAnswer = "";
    private int points = 1;

    // Creates a question and validates all supplied values.
    public Question(String text, String correctAnswer, int points) {
        setText(text);
        setCorrectAnswer(correctAnswer);
        setPoints(points);
    }

    // Creates a question with the default value of one point.
    public Question(String text, String correctAnswer) {
        this(text, correctAnswer, 1);
    }

    // ===== Getters =====
    // Returns the question text without exposing a mutable field.
    public String getText() { return text; }
    // Returns the expected answer.
    public String getCorrectAnswer() { return correctAnswer; }
    // Returns the number of points for this question.
    public int getPoints() { return points; }

    // ===== Setters =====
    // These setters are final so constructors cannot dispatch to an overridden subclass setter.
    public final void setText(String text) {
        if (text == null || text.trim().isEmpty()) {
            System.out.println("Error: question text cannot be empty.");
            return;
        }
        this.text = text;
    }

    // Validates and stores the correct answer; final prevents unsafe constructor-time overriding.
    public final void setCorrectAnswer(String correctAnswer) {
        if (correctAnswer == null || correctAnswer.trim().isEmpty()) {
            System.out.println("Error: correct answer cannot be empty.");
            return;
        }
        this.correctAnswer = correctAnswer;
    }

    // Validates the point value; final prevents unsafe constructor-time overriding.
    public final void setPoints(int points) {
        if (points <= 0) {
            System.out.println("Error: points must be greater than 0. Value " + points + " was rejected.");
            return;
        }
        this.points = points;
    }

    // Checks an open-ended answer without regard to letter case.
    public boolean isCorrect(String answer) {
        return answer != null && correctAnswer.equalsIgnoreCase(answer.trim());
    }

    // Compares this question's point value with another question.
    public boolean isWorthMoreThan(Question other) {
        return other != null && points > other.points;
    }

    // Returns the question category; subclasses override it for their own type.
    public String getType() { return "Open"; }

    // ===== Object methods =====
    // Returns a readable description and uses dynamic binding for the question type.
    @Override
    public String toString() {
        return "Question{type='" + getType() + "', text='" + text + "', points=" + points + "}";
    }

    // Defines logical equality by class, text, and correct answer.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Question question = (Question) o;
        return Objects.equals(text, question.text)
                && Objects.equals(correctAnswer, question.correctAnswer);
    }

    // Keeps the hash code consistent with equals(): equal questions have equal hash codes.
    @Override
    public int hashCode() { return Objects.hash(text, correctAnswer); }
}
