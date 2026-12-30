# Student Class Design and Management System

**Student:** Siddik Mohammed Siddik  
**Student Number:** 20233848  
**Programming Language:** Java 17

## About This Project

This project is based on the Student Class Design assignment. It was developed using Java and object-oriented programming concepts.

The project started with the implementation of different classes, including Student, Person, Course, Enrollment and Grade.

The practical work was then extended by developing a simple API using HTTP methods. For the final project, a graphical user interface (GUI) was added to make the student management system easier to use.

## Main Features

### 1. Student Class Implementation

The original implementation includes:

- Person class for common personal information.
- Student class for student details and course registrations.
- Course class for course information.
- Enrollment class for student course registrations.
- Grade class for grade information and GPA calculations.
- StudentRegistry class for managing student and course records.

### 2. Student API

A simple HTTP API was developed using Java.

The API supports four HTTP methods:

| Method | Description |
|---|---|
| GET | View student records |
| POST | Add a new student |
| PUT | Update student information |
| DELETE | Remove a student |

The API runs locally on port 8080.

### 3. Graphical User Interface

A simple GUI was developed using Java Swing.

The interface allows users to:

- Add new students.
- View registered students.
- Update a student's email address.
- Delete student records.
- Refresh the student list.

The GUI communicates with the Student API through HTTP requests.

## Technologies Used

- Java 17
- Object-Oriented Programming
- Java Swing
- Java HTTP Server
- HTTP methods (GET, POST, PUT and DELETE)
- Git and GitHub

## How to Run the Project

Make sure Java 17 or newer is installed.

### Step 1: Compile the project

Open a terminal in the project folder and run:

```bash
javac --add-modules jdk.httpserver -d out src/main/java/com/siddik/studentmanagement/*.java
```

### Step 2: Start the API

Run:

```bash
java --add-modules jdk.httpserver -cp out com.siddik.studentmanagement.StudentApiServer
```

The API will be available at:

`http://localhost:8080/students`

Keep this terminal open.

### Step 3: Start the GUI

Open another terminal in the same project folder and run:

```bash
java --add-modules jdk.httpserver -cp out com.siddik.studentmanagement.StudentManagementGUI
```

The Student Management System window should open.

## Testing the API

The following operations can be tested:

- GET: `http://localhost:8080/students`
- POST: Add a student using the GUI.
- PUT: Select a student and update their email.
- DELETE: Select a student and delete their record.

## Project Structure

```text
student-class-design/
├── docs/
│   └── student-class-diagram.puml
├── src/
│   └── main/
│       └── java/
│           └── com/siddik/studentmanagement/
│               ├── Person.java
│               ├── Student.java
│               ├── Course.java
│               ├── Enrollment.java
│               ├── Grade.java
│               ├── StudentRegistry.java
│               ├── Main.java
│               ├── StudentApiServer.java
│               └── StudentManagementGUI.java
├── .gitignore
└── README.md
```

## Notes

This project was developed as a learning exercise to understand object-oriented programming, API development and graphical user interfaces in Java.

The API currently stores student records in memory. This means records are not permanently saved when the server is restarted.

The project can be improved in the future by adding database storage, more student information and additional features.

Thank you for taking the time to review my project.
