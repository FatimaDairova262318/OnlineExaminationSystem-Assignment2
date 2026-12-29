import java.util.Objects;

// ===== Candidate class =====
// Represents a registered exam candidate and encapsulates personal data and score.
public class Candidate {
    // ===== Fields =====
    // Private fields protect candidate information and score (encapsulation).
    private String fullName = "Unknown";
    private String email = "no-email";
    private int score = 0;

    // Creates a candidate with validated name and e-mail.
    public Candidate(String fullName, String email) {
        setFullName(fullName);
        setEmail(email);
    }

    // Creates a candidate and initializes the score after basic registration.
    public Candidate(String fullName, String email, int score) {
        this(fullName, email);
        setScore(score);
    }

    // ===== Getters =====
    // Returns the candidate name.
    public String getFullName() { return fullName; }
    // Returns the candidate e-mail.
    public String getEmail() { return email; }
    // Returns the current exam score.
    public int getScore() { return score; }

    // ===== Setters =====
    // These setters are final to prevent constructor-time calls from dispatching to subclass overrides.
    public final void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            System.out.println("Error: name cannot be empty.");
            return;
        }
        this.fullName = fullName;
    }

    // Validates and stores the candidate e-mail.
    public final void setEmail(String email) {
        if (email == null || !email.contains("@") || email.trim().isEmpty()) {
            System.out.println("Error: e-mail '" + email + "' is not valid (it must contain @).");
            return;
        }
        this.email = email;
    }

    // Rejects negative scores before storing the value.
    public final void setScore(int score) {
        if (score < 0) {
            System.out.println("Error: score cannot be negative.");
            return;
        }
        this.score = score;
    }

    // Adds positive points earned by the candidate.
    public void addPoints(int points) {
        if (points > 0) score = score + points;
    }

    // Resets the score before checking a new attempt.
    public void resetScore() { score = 0; }

    // Checks whether this candidate scored more than another candidate.
    public boolean hasHigherScoreThan(Candidate other) {
        return other != null && score > other.score;
    }

    // ===== Object methods =====
    // Returns a readable summary of the candidate.
    @Override
    public String toString() {
        return "Candidate{name='" + fullName + "', email='" + email + "', score=" + score + "}";
    }

    // Compares candidates by e-mail, ignoring letter case.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Candidate candidate = (Candidate) o;
        return email.equalsIgnoreCase(candidate.email);
    }

    // Equal e-mails ignoring case must produce equal hash codes (equals/hashCode contract).
    @Override
    public int hashCode() { return Objects.hash(email.toLowerCase()); }
}
