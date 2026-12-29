import java.util.Objects;

/** A regular open-ended exam question. */
public class Question {
    private String text = "No text";
    private String correctAnswer = "";
    private int points = 1;

    public Question(String text, String correctAnswer, int points) {
        setText(text);
        setCorrectAnswer(correctAnswer);
        setPoints(points);
    }

    public Question(String text, String correctAnswer) {
        this(text, correctAnswer, 1);
    }

    public String getText() { return text; }
    public String getCorrectAnswer() { return correctAnswer; }
    public int getPoints() { return points; }

    public void setText(String text) {
        if (text == null || text.trim().isEmpty()) {
            System.out.println("Error: question text cannot be empty.");
            return;
        }
        this.text = text;
    }

    public void setCorrectAnswer(String correctAnswer) {
        if (correctAnswer == null || correctAnswer.trim().isEmpty()) {
            System.out.println("Error: correct answer cannot be empty.");
            return;
        }
        this.correctAnswer = correctAnswer;
    }

    public void setPoints(int points) {
        if (points <= 0) {
            System.out.println("Error: points must be greater than 0. Value " + points + " was rejected.");
            return;
        }
        this.points = points;
    }

    public boolean isCorrect(String answer) {
        return answer != null && correctAnswer.equalsIgnoreCase(answer.trim());
    }

    public boolean isWorthMoreThan(Question other) {
        return other != null && points > other.points;
    }

    public String getType() { return "Open"; }

    @Override
    public String toString() {
        return "Question{type='" + getType() + "', text='" + text + "', points=" + points + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Question question = (Question) o;
        return Objects.equals(text, question.text)
                && Objects.equals(correctAnswer, question.correctAnswer);
    }

    @Override
    public int hashCode() { return Objects.hash(text, correctAnswer); }
}
