# Assignment 1: Object-Oriented Student Management System

A small Java console application that models students and courses using core object-oriented principles: encapsulation, data hiding, composition and arrays of objects.

---

## A. Project Overview

**Purpose.** The program stores information about students (name, ID, major, GPA, credits), groups them into a course, and runs simple analytics: the course average GPA, the student with the most credits, the student with the highest GPA, the number of honors students and the total credits earned.

**Classes**

| Class | Role |
|-------|------|
| `Student` | Holds one student's data and the logic that belongs to a student (adding credits, updating GPA, honors check). |
| `Course` | Holds a course name, an instructor and a fixed-size array of `Student` objects; calculates course statistics. |
| `Main` | Driver program: creates students, changes their data, builds a course, demonstrates error handling and processes an array of students with static helper methods. |

**How the project uses the topics from class**

- **Data types and variables:** `String`, `int`, `double`, `boolean`, constants (`static final`).
- **Conditions:** validation in setters, honors check, finding maximums.
- **Loops:** `for` and enhanced `for` loops over arrays in `Course` and `Main`.
- **Arrays:** `Student[]` inside `Course`, and a `Student[]` of six students in `Main`, plus parallel `double[]`/`int[]` arrays for test data.
- **Classes, objects, constructors, methods:** `Student` and `Course`, each with its own constructor and methods.
- **Encapsulation and data hiding:** every field is `private`; other classes can only use public getters and setters.
- **Abstraction:** callers use methods such as `isHonors()` or `courseAverageGPA()` without knowing how they are calculated.
- **Composition:** a `Course` *has* `Student` objects.
- **Error handling:** invalid GPA, negative credits, empty text and array indexes outside the valid range are all detected.

---

## B. Class Descriptions

### `Student`

**Fields (all `private`)**

| Field | Type | Meaning |
|-------|------|---------|
| `name` | `String` | Full name |
| `id` | `String` | Student ID |
| `major` | `String` | Academic program |
| `gpa` | `double` | Current GPA (0.0–4.0) |
| `credits` | `int` | Total earned credits (≥ 0) |

**Constructor:** `Student(String name, String id, String major)` sets the three text fields (through the validating setters) and starts with `gpa = 0.0` and `credits = 0`.

**Methods**

| Method | Description |
|--------|-------------|
| `getName()`, `getId()`, `getMajor()`, `getGpa()`, `getCredits()` | Getters for all fields |
| `setName()`, `setId()`, `setMajor()`, `setGpa()`, `setCredits()` | Setters with validation: text must not be empty, GPA must be 0.0–4.0, credits must not be negative. Invalid values throw `IllegalArgumentException`. |
| `addCredits(int c)` | Adds a positive number of credits |
| `updateGPA(double newGPA)` | Sets a new GPA (validated) |
| `isHonors()` | Returns `true` if GPA ≥ 3.5 |
| `toString()` | Returns e.g. `Student[id=S001, name=..., major=..., GPA=3.80, credits=60, honors=yes]` |

### `Course`

**Fields (all `private`):** `courseName` (`String`), `instructor` (`String`), `students` (`Student[]`).

**Constructor:** `Course(String courseName, String instructor, int size)` creates an empty array with room for `size` students (`size` must be positive).

**Methods**

| Method | Description |
|--------|-------------|
| `addStudent(Student s, int index)` | Puts a student at a position in the array. Returns `false` and prints an error if the index is outside the array or the student is `null`; prints a warning if it replaces an existing student. |
| `courseAverageGPA()` | Average GPA of enrolled students (0.0 if empty) |
| `highestCreditStudent()` | Student with the most credits (`null` if empty) |
| `toString()` | Course summary plus a list of every slot |
| Getters/setters, `getCapacity()`, `getEnrolledCount()` | Helper accessors |

**Composition relationship.** `Course` owns an array of `Student` objects. The course does not copy or expose the array; it works with students only through their public methods (`getGpa()`, `getCredits()`). This is a *has-a* relationship: a course is made up of students.

```mermaid
classDiagram
    class Student {
        -String name
        -String id
        -String major
        -double gpa
        -int credits
        +Student(name, id, major)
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

### `Main` (driver)

1. Creates an array of six `Student` objects and prints them.
2. Updates each student's GPA and credits, then prints them again with `toString()`.
3. Shows error handling (GPA 5.2, negative credits, empty name).
4. Creates a `Course`, inserts five students (and tries an invalid index 7), prints the course, the highest-credit student and the average GPA.
5. Processes the student array with three static methods:
   - `Student getTopStudent(Student[] arr)`: highest GPA
   - `int countHonors(Student[] arr)`: number of students with GPA ≥ 3.5
   - `int totalCredits(Student[] arr)`: sum of all credits

---

## C. Instructions to Compile and Run

Requires JDK 8 or newer.

```bash
cd src
javac *.java
java Main
```

**In IntelliJ IDEA:** open the project folder, mark `src` as *Sources Root* if needed (right-click → *Mark Directory as → Sources Root*), open `Main.java` and click the green ▶ Run button.

---

## D. Screenshots

Program output:

![Program output](docs/screenshots/program_output.png)

What the screenshot shows:

- **Section 1–2:** students are created with GPA 0.00 and 0 credits, then updated; `toString()` prints the details and honors status.
- **Section 3:** invalid data is rejected with clear messages.
- **Section 4:** the course lists its five students; index 7 is rejected; Madina Omarova has the most credits (90); the course average GPA is 3.43.
- **Section 5:** top student is Aigerim Seitkali (GPA 3.95), 3 honors students, 352 total credits.

---

## E. Reflection

<!-- Tip: rewrite this section in your own words before submitting. -->

While working on this assignment I learned how to design classes that protect their own data. Making every field `private` and putting validation in the setters means a `Student` can never end up with a GPA of 5.2 or negative credits, no matter which part of the program changes it. I also practised composition by making `Course` hold an array of `Student` objects, and learned to write small static methods that each do one job on an array (find the top student, count honors, sum credits).

The main challenge was handling arrays safely: a fixed-size array can contain empty (`null`) slots and can be given an index that is out of range, so every loop had to check for `null` and `addStudent` had to check the index before writing. Choosing between throwing an exception and returning `false` was another decision: I used exceptions for invalid data in `Student` and a boolean result with a message in `addStudent`. Encapsulation made this easier, because all checks live in one place and the rest of the code can trust the objects. OOP also made the program easier to read and extend: adding a new statistic only means adding a method, without touching how students are stored.

---

## Repository Structure

```
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   │   └── program_output.png
│   └── uml-diagram.md
├── README.md
└── .gitignore
```
