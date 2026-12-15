import java.util.Locale;

/**
 * Represents a course that contains a fixed-size array of students.
 * Course "has-a" collection of Student objects (composition).
 */
public final class Course {

    private String courseName;
    private String instructor;
    private Student[] students;

    /**
     * Creates a course with room for a fixed number of students.
     *
     * @param courseName name of the course
     * @param instructor instructor name
     * @param size       maximum number of students (must be positive)
     */
    public Course(String courseName, String instructor, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive, got: " + size);
        }
        setCourseName(courseName);
        setInstructor(instructor);
        this.students = new Student[size];
    }

    // ---------- Getters / setters ----------

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        this.courseName = courseName.trim();
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be empty");
        }
        this.instructor = instructor.trim();
    }

    /** @return maximum number of students in this course */
    public int getCapacity() {
        return students.length;
    }

    /** @return number of non-empty slots in the student array */
    public int getEnrolledCount() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }

    // ---------- Required methods ----------

    /**
     * Inserts a student at the given position of the array.
     *
     * @param s     student to add (not null)
     * @param index position in the array (0 .. size-1)
     * @return true if the student was added, false if the index is invalid
     */
    public boolean addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return false;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of range (0-"
                    + (students.length - 1) + "). Student " + s.getName() + " was not added.");
            return false;
        }
        if (students[index] != null) {
            System.out.println("Warning: slot " + index + " was occupied by "
                    + students[index].getName() + ", replacing with " + s.getName() + ".");
        }
        students[index] = s;
        return true;
    }

    /**
     * @return average GPA of enrolled students, or 0.0 if the course is empty
     */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /**
     * @return the student with the most credits, or null if the course is empty
     */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "Course: %s | Instructor: %s | Enrolled: %d/%d | Avg GPA: %.2f%n",
                courseName, instructor, getEnrolledCount(), students.length, courseAverageGPA()));
        for (int i = 0; i < students.length; i++) {
            sb.append("  [").append(i).append("] ")
              .append(students[i] == null ? "(empty)" : students[i].toString())
              .append(System.lineSeparator());
        }
        return sb.toString();
    }
}
