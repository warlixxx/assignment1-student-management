public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("Error: wrong index " + index);
        }
    }

    // Empty places in the array are null, so they are skipped
    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum = sum + s.getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    // Returns null if the course has no students
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null) {
                if (best == null || s.getCredits() > best.getCredits()) {
                    best = s;
                }
            }
        }
        return best;
    }

    public String toString() {
        String result = "Course: " + courseName + ", instructor: " + instructor;
        for (Student s : students) {
            if (s != null) {
                result = result + "\n" + s;
            }
        }
        return result;
    }
}
