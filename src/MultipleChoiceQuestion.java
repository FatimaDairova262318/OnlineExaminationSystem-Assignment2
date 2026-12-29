import java.util.Arrays;

// ===== MultipleChoiceQuestion class =====
// Inheritance: this specialized question reuses the common Question fields and methods.
public class MultipleChoiceQuestion extends Question {
    // ===== Fields =====
    // Stores the available answers; a copy is used to preserve encapsulation.
    private String[] options;

    // Creates a multiple-choice question and copies its options.
    public MultipleChoiceQuestion(String text, String correctAnswer, int points, String[] options) {
        super(text, correctAnswer, points);
        if (options == null || options.length == 0) {
            System.out.println("Error: options cannot be empty.");
            this.options = new String[0];
        } else {
            this.options = options.clone();
        }
    }

    // Creates a multiple-choice question worth one point.
    public MultipleChoiceQuestion(String text, String correctAnswer, String[] options) {
        this(text, correctAnswer, 1, options);
    }

    // ===== Getters =====
    // Returns a copy so callers cannot change the stored options.
    public String[] getOptions() { return options.clone(); }

    // Accepts either the correct option letter or its text without the letter prefix.
    @Override
    public boolean isCorrect(String answer) {
        if (answer == null) return false;
        String value = answer.trim();
        if (getCorrectAnswer().equalsIgnoreCase(value)) return true;
        for (int i = 0; i < options.length; i++) {
            String option = options[i].trim();
            int closingBracket = option.indexOf(')');
            if (closingBracket >= 0) {
                String letter = option.substring(0, closingBracket).trim();
                String optionText = option.substring(closingBracket + 1).trim();
                if (getCorrectAnswer().equalsIgnoreCase(letter)
                        && optionText.equalsIgnoreCase(value)) return true;
            }
        }
        return false;
    }

    // Overrides the base category; calls through Question references use dynamic binding.
    @Override
    public String getType() { return "Multiple choice"; }

    // Adds the available options to the inherited question description.
    @Override
    public String toString() {
        return super.toString() + ", options=" + Arrays.toString(options);
    }

    // Includes options in logical equality after checking the inherited question data.
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        MultipleChoiceQuestion other = (MultipleChoiceQuestion) o;
        return Arrays.equals(options, other.options);
    }

    // Keeps the hash code consistent with equals(), including the options array.
    @Override
    public int hashCode() { return 31 * super.hashCode() + Arrays.hashCode(options); }
}
