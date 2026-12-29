// ===== TrueFalseQuestion class =====
// Inheritance: represents a true/false question using the common Question behavior.
public class TrueFalseQuestion extends Question {
    // Creates a true/false question with the specified point value.
    public TrueFalseQuestion(String text, boolean correct, int points) {
        super(text, String.valueOf(correct), points);
    }

    // Creates a true/false question worth one point.
    public TrueFalseQuestion(String text, boolean correct) {
        this(text, correct, 1);
    }

    // Accepts true/false and their short forms t/f.
    @Override
    public boolean isCorrect(String answer) {
        if (answer == null) return false;
        String value = answer.trim();
        if (value.equalsIgnoreCase("t")) value = "true";
        if (value.equalsIgnoreCase("f")) value = "false";
        return getCorrectAnswer().equalsIgnoreCase(value);
    }

    // Overrides the base category; calls through Question references use dynamic binding.
    @Override
    public String getType() { return "True/False"; }

    // Adds the accepted answer format to the inherited question description.
    @Override
    public String toString() { return super.toString() + ", answers=[true/false]"; }

    // Uses the base question equality rule because this class adds no fields.
    @Override
    public boolean equals(Object o) { return super.equals(o); }

    // Uses the base hash code to preserve the equals/hashCode contract.
    @Override
    public int hashCode() { return super.hashCode(); }
}
