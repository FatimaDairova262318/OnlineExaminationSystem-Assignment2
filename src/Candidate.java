import java.util.Objects;

/** A person registered for an exam. */
public class Candidate {
    private String fullName = "Unknown";
    private String email = "no-email";
    private int score = 0;

    public Candidate(String fullName, String email) {
        setFullName(fullName);
        setEmail(email);
    }

    public Candidate(String fullName, String email, int score) {
        this(fullName, email);
        setScore(score);
    }

    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public int getScore() { return score; }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            System.out.println("Error: name cannot be empty.");
            return;
        }
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@") || email.trim().isEmpty()) {
            System.out.println("Error: e-mail '" + email + "' is not valid (it must contain @).");
            return;
        }
        this.email = email;
    }

    public void setScore(int score) {
        if (score < 0) {
            System.out.println("Error: score cannot be negative.");
            return;
        }
        this.score = score;
    }

    public void addPoints(int points) {
        if (points > 0) score = score + points;
    }

    public void resetScore() { score = 0; }

    public boolean hasHigherScoreThan(Candidate other) {
        return other != null && score > other.score;
    }

    @Override
    public String toString() {
        return "Candidate{name='" + fullName + "', email='" + email + "', score=" + score + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Candidate candidate = (Candidate) o;
        return Objects.equals(email, candidate.email);
    }

    @Override
    public int hashCode() { return Objects.hash(email); }
}
