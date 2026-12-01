# Student Class Design — Java Implementation

**Student:** Siddik Mohammed Siddik  
**Student number:** 20233848  
**Language:** Java 17  

## Overview

This project is a Java implementation of a student class design. It models students, courses and the registration relationship between them, then demonstrates the classes working together in a small runnable example.

The main idea is to keep each class responsible for its own data and behavior. `Person` contains details shared by people, `Student` extends it with a student ID and registrations, `Course` describes a course, and `Enrollment` represents a student's registration in a course. `StudentRegistry` is the place that keeps the records and coordinates registration and withdrawal.

## Class structure

| Class | Responsibility |
|---|---|
| `Person` | Shared name and email information; base class for a student. |
| `Student` | Student ID, course registrations, and GPA calculation. |
| `Course` | Course code, title, and credit value. |
| `Enrollment` | Connects a student to a course and stores an optional grade. |
| `Grade` | Grade options and their GPA point values. |
| `StudentRegistry` | Stores students and courses, checks registration, and handles withdrawals. |
| `Main` | Runs a sample scenario to demonstrate the code. |

A PlantUML version of the class diagram is available in [`docs/student-class-diagram.puml`](docs/student-class-diagram.puml).

## Features demonstrated

- Creating and registering students and courses
- Preventing duplicate student IDs and course codes
- Enrolling a student in a course
- Preventing duplicate enrollment in the same course
- Withdrawing from a course
- Assigning grades and calculating a credit-weighted GPA
- Basic input validation and encapsulation

## Run the project

You need a Java 17 (or newer) JDK installed.

From the project root, compile:


```bash
javac -d out src/main/java/com/siddik/studentmanagement/*.java
```

Run the sample:


```bash
java -cp out com.siddik.studentmanagement.Main
```

## Example output

```text
STUDENT PROFILE
Name: Siddik Mohammed Siddik
Student ID: 20233848
Email: siddik@example.com

COURSE REGISTRATIONS
- SE101 - Introduction to Programming (4 credits) | Grade: A_MINUS
- SE202 - Database Systems (3 credits) | Grade: B_PLUS

GPA (4.0 scale): 3.53
```

## Project layout

```text
student-class-design-siddik-20233848/
├── docs/
│   └── student-class-diagram.puml
├── src/main/java/com/siddik/studentmanagement/
│   ├── Person.java
│   ├── Student.java
│   ├── Course.java
│   ├── Enrollment.java
│   ├── Grade.java
│   ├── StudentRegistry.java
│   └── Main.java
└── README.md
```

## Notes

This is a compact learning project intended to show the mapping from classes and relationships to Java code. The example records and grades in `Main` are sample data, not real academic records.
