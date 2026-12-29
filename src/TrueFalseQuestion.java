public class TrueFalseQuestion extends Question {
    public TrueFalseQuestion(String text, boolean correct, int points) {
        super(text, String.valueOf(correct), points);
    }

    public TrueFalseQuestion(String text, boolean correct) {
        this(text, correct, 1);
    }

    @Override
    public boolean isCorrect(String answer) {
        if (answer == null) return false;
        String value = answer.trim();
        if (value.equalsIgnoreCase("t")) value = "true";
        if (value.equalsIgnoreCase("f")) value = "false";
        return getCorrectAnswer().equalsIgnoreCase(value);
    }

    @Override
    public String getType() { return "True/False"; }

    @Override
    public String toString() { return super.toString(); }

    @Override
    public boolean equals(Object o) { return super.equals(o); }

    @Override
    public int hashCode() { return super.hashCode(); }
}
