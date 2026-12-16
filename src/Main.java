public class Main {

    public static void main(String[] args) {
        // Create students
        Student[] students = new Student[5];
        students[0] = new Student("Aruzhan Bekova", "S001", "Software Engineering");
        students[1] = new Student("Dias Nurlanov", "S002", "Computer Science");
        students[2] = new Student("Aigerim Seitkali", "S003", "Cybersecurity");
        students[3] = new Student("Timur Akhmetov", "S004", "Data Science");
        students[4] = new Student("Madina Omarova", "S005", "Software Engineering");

        // Change GPA and credits
        double[] gpas = {3.8, 3.2, 3.95, 2.7, 3.5};
        int[] credits = {60, 45, 75, 30, 90};
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
            System.out.println(students[i]);
        }

        // Invalid data
        System.out.println();
        students[0].updateGPA(5.2);
        students[1].addCredits(-10);

        // Create a course and add students
        Course course = new Course("Object-Oriented Programming", "Aidana Aidynkyzy", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        course.addStudent(students[0], 7); // wrong index

        System.out.println();
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        // Round to 2 digits after the point
        double average = Math.round(course.courseAverageGPA() * 100) / 100.0;
        System.out.println("Average GPA: " + average);

        // Array processing
        System.out.println();
        System.out.println("Top student: " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for (Student s : arr) {
            if (s.getGpa() > top.getGpa()) {
                top = s;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            total = total + s.getCredits();
        }
        return total;
    }
}
