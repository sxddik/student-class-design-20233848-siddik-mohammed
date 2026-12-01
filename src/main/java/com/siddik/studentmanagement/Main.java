package com.siddik.studentmanagement;

/** Small runnable example demonstrating the student system. */
public class Main {
    public static void main(String[] args) {
        StudentRegistry registry = new StudentRegistry();

        Student student = new Student("Siddik", "Mohammed Siddik", "siddik@example.com", "20233848");
        registry.addStudent(student);

        Course programming = new Course("SE101", "Introduction to Programming", 4);
        Course databases = new Course("SE202", "Database Systems", 3);
        registry.addCourse(programming);
        registry.addCourse(databases);

        Enrollment first = registry.enroll(student.getStudentId(), "SE101");
        Enrollment second = registry.enroll(student.getStudentId(), "SE202");
        first.setGrade(Grade.A_MINUS);
        second.setGrade(Grade.B_PLUS);

        System.out.println("STUDENT PROFILE");
        System.out.println("Name: " + student.getFullName());
        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Email: " + student.getEmail());
        System.out.println("\nCOURSE REGISTRATIONS");
        for (Enrollment enrollment : student.getEnrollments()) {
            System.out.println("- " + enrollment.getCourse() + " | Grade: " + enrollment.getGrade());
        }
        System.out.printf("\nGPA (4.0 scale): %.2f%n", student.calculateGpa());
    }
}
