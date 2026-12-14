import java.util.Locale;

/**
 * Driver program for the Student Management System.
 * Demonstrates the Student and Course classes and processes an array of students.
 */
public class Main {

    public static void main(String[] args) {
        printHeader("1. Creating students");
        Student[] students = {
                new Student("Aruzhan Bekova", "S001", "Software Engineering"),
                new Student("Dias Nurlanov", "S002", "Computer Science"),
                new Student("Aigerim Seitkali", "S003", "Cybersecurity"),
                new Student("Timur Akhmetov", "S004", "Data Science"),
                new Student("Madina Omarova", "S005", "Software Engineering"),
                new Student("Yerlan Zhumabek", "S006", "Big Data Analysis")
        };
        printStudents(students);

        printHeader("2. Updating GPAs and credits");
        double[] gpas = {3.8, 3.2, 3.95, 2.7, 3.5, 3.1};
        int[] credits = {60, 45, 75, 30, 90, 52};
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
        }
        printStudents(students);

        printHeader("3. Error handling (invalid data)");
        try {
            students[0].updateGPA(5.2);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            students[1].addCredits(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new Student("", "S007", "Math");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        printHeader("4. Course with composition");
        Course course = new Course("Object-Oriented Programming", "Aidana Aidynkyzy", 5);
        for (int i = 0; i < 5; i++) {
            course.addStudent(students[i], i);
        }
        course.addStudent(students[5], 7); // invalid index, handled gracefully
        System.out.print(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        System.out.printf(Locale.US, "Course average GPA: %.2f%n", course.courseAverageGPA());

        printHeader("5. Student array processing");
        System.out.println("Top student (highest GPA): " + getTopStudent(students));
        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));
    }

    /** Returns the student with the highest GPA, or null for an empty array. */
    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /** Counts students whose GPA is 3.5 or higher. */
    public static int countHonors(Student[] arr) {
        int count = 0;
        if (arr == null) {
            return count;
        }
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    /** Sums the credits of all students in the array. */
    public static int totalCredits(Student[] arr) {
        int total = 0;
        if (arr == null) {
            return total;
        }
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    private static void printStudents(Student[] arr) {
        for (Student s : arr) {
            System.out.println(s);
        }
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
