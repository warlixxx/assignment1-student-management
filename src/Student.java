import java.util.Locale;

/**
 * Represents a university student with basic academic information.
 * All fields are private and accessed only through getters/setters,
 * which validate input to keep the object in a consistent state.
 */
public final class Student {

    /** Minimum GPA required for honors status. */
    private static final double HONORS_THRESHOLD = 3.5;
    private static final double MIN_GPA = 0.0;
    private static final double MAX_GPA = 4.0;

    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    /**
     * Creates a new student. GPA starts at 0.0 and credits at 0.
     *
     * @param name  full name of the student
     * @param id    student ID
     * @param major academic program
     */
    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    // ---------- Getters ----------

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    // ---------- Setters (with validation) ----------

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public void setId(String id) {
        this.id = requireText(id, "ID");
    }

    public void setMajor(String major) {
        this.major = requireText(major, "Major");
    }

    public void setGpa(double gpa) {
        if (gpa < MIN_GPA || gpa > MAX_GPA) {
            throw new IllegalArgumentException(
                    "GPA must be between " + MIN_GPA + " and " + MAX_GPA + ", got: " + gpa);
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative, got: " + credits);
        }
        this.credits = credits;
    }

    // ---------- Utility methods ----------

    /**
     * Increases the total number of earned credits.
     *
     * @param c number of credits to add (must be positive)
     */
    public void addCredits(int c) {
        if (c <= 0) {
            throw new IllegalArgumentException("Credits to add must be positive, got: " + c);
        }
        setCredits(this.credits + c);
    }

    /**
     * Sets a new GPA value (validated through the setter).
     *
     * @param newGPA new GPA in the range 0.0 - 4.0
     */
    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    /**
     * @return true if the student's GPA is 3.5 or higher
     */
    public boolean isHonors() {
        return gpa >= HONORS_THRESHOLD;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Student[id=%s, name=%s, major=%s, GPA=%.2f, credits=%d, honors=%s]",
                id, name, major, gpa, credits, isHonors() ? "yes" : "no");
    }

    /** Checks that a text value is not null or blank and returns it trimmed. */
    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return value.trim();
    }
}
