package com.siddik.studentmanagement;

/** Connects one student to one course and records an optional grade. */
public class Enrollment {
    private final Student student;
    private final Course course;
    private Grade grade;

    Enrollment(Student student, Course course) {
        if (student == null || course == null) throw new IllegalArgumentException("Student and course are required.");
        this.student = student;
        this.course = course;
    }

    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public Grade getGrade() { return grade; }
    public void setGrade(Grade grade) { this.grade = grade; }

    @Override
    public String toString() {
        return student.getFullName() + " -> " + course.getCourseCode() + (grade == null ? " (grade pending)" : " (" + grade + ")");
    }
}
