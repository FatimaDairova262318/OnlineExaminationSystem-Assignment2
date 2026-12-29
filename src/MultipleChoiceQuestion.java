import java.util.Arrays;

public class MultipleChoiceQuestion extends Question {
    private String[] options;

    public MultipleChoiceQuestion(String text, String correctAnswer, int points, String[] options) {
        super(text, correctAnswer, points);
        if (options == null || options.length == 0) {
            System.out.println("Error: options cannot be empty.");
            this.options = new String[0];
        } else {
            this.options = options.clone();
        }
    }

    public MultipleChoiceQuestion(String text, String correctAnswer, String[] options) {
        this(text, correctAnswer, 1, options);
    }

    public String[] getOptions() { return options.clone(); }

    @Override
    public boolean isCorrect(String answer) {
        return answer != null && getCorrectAnswer().equalsIgnoreCase(answer.trim());
    }

    @Override
    public String getType() { return "Multiple choice"; }

    @Override
    public String toString() {
        return super.toString() + ", options=" + Arrays.toString(options);
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        MultipleChoiceQuestion other = (MultipleChoiceQuestion) o;
        return Arrays.equals(options, other.options);
    }

    @Override
    public int hashCode() { return 31 * super.hashCode() + Arrays.hashCode(options); }
}
