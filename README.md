# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This is a small Java console program. It stores information about students, puts them into a course and calculates simple statistics.

- `Student` stores the data of one student.
- `Course` stores a course and an array of its students.
- `Main` creates the objects, changes their data and prints the results.

Topics used: data types, variables, conditions, loops, arrays, classes and objects, constructors, methods, static methods, access modifiers, getters and setters.

## B. Class Descriptions

### Student

Private fields: `name`, `id`, `major`, `gpa`, `credits`.

The constructor takes `name`, `id` and `major`. GPA and credits start at 0.

| Method | What it does |
|--------|--------------|
| getters and setters | Read and change every field. GPA must be from 0.0 to 4.0, credits cannot be negative |
| `addCredits(int c)` | Adds credits |
| `updateGPA(double newGPA)` | Sets a new GPA |
| `isHonors()` | Returns true if GPA is 3.5 or higher |
| `toString()` | Returns the student as text |

If the value is wrong, the program prints an error and keeps the old value.

### Course

Private fields: `courseName`, `instructor`, `students` (array of `Student`).

The constructor takes the course name, the instructor and the array size.

| Method | What it does |
|--------|--------------|
| `addStudent(Student s, int index)` | Puts a student into the array, prints an error if the index is wrong |
| `courseAverageGPA()` | Returns the average GPA |
| `highestCreditStudent()` | Returns the student with the most credits |
| `toString()` | Returns the course and its students as text |

This is composition: a `Course` has `Student` objects inside it. The UML diagram is in [docs/uml-diagram.md](docs/uml-diagram.md).

### Main

Has three static methods for the array: `getTopStudent`, `countHonors` and `totalCredits`.

## C. Instructions to Compile and Run

```bash
cd src
javac *.java
java Main
```

## D. Screenshots

![Program output](docs/screenshots/program_output.png)

Expected output:

```
S001: Aruzhan Bekova, Software Engineering, GPA: 3.8, credits: 60
S002: Dias Nurlanov, Computer Science, GPA: 3.2, credits: 45
S003: Aigerim Seitkali, Cybersecurity, GPA: 3.95, credits: 75
S004: Timur Akhmetov, Data Science, GPA: 2.7, credits: 30
S005: Madina Omarova, Software Engineering, GPA: 3.5, credits: 90

Error: GPA must be between 0.0 and 4.0
Error: credits to add must be positive
Error: wrong index 7

Course: Object-Oriented Programming, instructor: Aidana Aidynkyzy
S001: Aruzhan Bekova, Software Engineering, GPA: 3.8, credits: 60
S002: Dias Nurlanov, Computer Science, GPA: 3.2, credits: 45
S003: Aigerim Seitkali, Cybersecurity, GPA: 3.95, credits: 75
S004: Timur Akhmetov, Data Science, GPA: 2.7, credits: 30
S005: Madina Omarova, Software Engineering, GPA: 3.5, credits: 90
Highest-credit student: S005: Madina Omarova, Software Engineering, GPA: 3.5, credits: 90
Average GPA: 3.43

Top student: S003: Aigerim Seitkali, Cybersecurity, GPA: 3.95, credits: 75
Honors students: 3
Total credits: 300
```

## E. Reflection

It was interesting for me to try something new. The work was exciting and fun, and I enjoyed seeing how classes, objects and arrays work together in one program. I also tried Git, GitHub and IntelliJ IDEA together, and that was a cool experience.

One difficulty was the number format: the first version printed `3,95` instead of `3.95` because of the Russian settings on my computer. Another one was that the first version of the code was too complicated, so it was made simpler with `if/else` and simple loops. This project also shows why encapsulation is useful: the fields are private and the setters check the values, so a student cannot get a GPA of 5.2 or negative credits. OOP keeps the student data and the methods that work with it in one place.

