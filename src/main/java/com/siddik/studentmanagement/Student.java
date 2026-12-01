package com.siddik.studentmanagement;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/** A student and their academic course registrations. */
public class Student extends Person {
    private final String studentId;
    private final List<Enrollment> enrollments = new ArrayList<>();

    public Student(String firstName, String lastName, String email, String studentId) {
        super(firstName, lastName, email);
        this.studentId = requireText(studentId, "Student ID");
    }

    public String getStudentId() { return studentId; }
    public List<Enrollment> getEnrollments() { return Collections.unmodifiableList(enrollments); }

    boolean addEnrollment(Enrollment enrollment) {
        if (enrollment == null || enrollments.contains(enrollment)) return false;
        enrollments.add(enrollment);
        return true;
    }

    boolean removeEnrollment(Enrollment enrollment) {
        return enrollments.remove(enrollment);
    }

    public int getRegisteredCourseCount() { return enrollments.size(); }

    public double calculateGpa() {
        double weightedPoints = 0;
        int credits = 0;
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getGrade() != null) {
                weightedPoints += enrollment.getGrade().getGradePoints() * enrollment.getCourse().getCredits();
                credits += enrollment.getCourse().getCredits();
            }
        }
        return credits == 0 ? 0.0 : weightedPoints / credits;
    }
}
