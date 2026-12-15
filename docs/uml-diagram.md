# UML Class Diagram

```mermaid
classDiagram
    class Student {
        -String name
        -String id
        -String major
        -double gpa
        -int credits
        +Student(name, id, major)
        +getters / setters
        +addCredits(int c)
        +updateGPA(double newGPA)
        +isHonors() boolean
        +toString() String
    }
    class Course {
        -String courseName
        -String instructor
        -Student[] students
        +Course(courseName, instructor, size)
        +addStudent(Student s, int index) boolean
        +courseAverageGPA() double
        +highestCreditStudent() Student
        +toString() String
    }
    class Main {
        +main(String[] args)
        +getTopStudent(Student[] arr)$ Student
        +countHonors(Student[] arr)$ int
        +totalCredits(Student[] arr)$ int
    }
    Course "1" *-- "0..*" Student : contains
    Main ..> Course : uses
    Main ..> Student : uses
```
