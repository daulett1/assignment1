## Assignment 1: Student Management System

## Project Overview

This project is a simple student management program in Java built around object-oriented programming concepts. It has a `Student` class for storing student data and checking honors status, a `Course` class that uses an array of `Student` objects to represent course enrollment and calculate stats, and `Main` to test everything and process an array of students.

## Class Descriptions
### Student
- Private fields: `name`, `id`, `major`, `gpa`, `credits`.
- Constructor takes `name`, `id`, and `major`, and sets `gpa = 0.0` and `credits = 0`.
- Methods: getters and setters for all fields, `addCredits(int c)` to add credits, `updateGPA(double newGPA)` to update GPA, `isHonors()` (returns `true` if `gpa >= 3.5`), and `toString()` to print student info.

### Course
- Private fields: `courseName`, `instructor`, and `students[]` (an array of `Student` objects). This shows composition because a course contains students.
- Constructor takes `courseName`, `instructor`, and array size.
- Methods: `addStudent(Student s, int index)` to put a student into the array, `courseAverageGPA()` to calculate the average GPA, `highestCreditStudent()` to find the student with the most credits, and `toString()` to print course details.

### Main
- Creates `Student` objects, updates their GPA and credits, adds them to a `Course`, and prints the results.
- Also contains static methods to work with a `Student[]` array: `getTopStudent(Student[] arr)`, `countHonors(Student[] arr)`, and `totalCredits(Student[] arr)`.

## How to Compile and Run
Open a terminal in the `src` folder and run:

```bash 
javac *.java
java Main
```
## Screenshots
![Program Output](screenshots/output.png)
The screenshot shows the console output from Main,
including the top GPA student, honors count, total credits, course info, average GPA, and highest-credit student.

## Reflection

While doing this assignment, I practiced working with classes, constructors, getters/setters, arrays of objects, and composition between Course and Student.