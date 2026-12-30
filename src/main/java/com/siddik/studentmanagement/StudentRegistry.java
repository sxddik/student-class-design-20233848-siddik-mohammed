package com.siddik.studentmanagement;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/** Keeps the student and course records and handles registrations between them. */
public class StudentRegistry {
    private final Map<String, Student> students = new LinkedHashMap<>();
    private final Map<String, Course> courses = new LinkedHashMap<>();

    public void addStudent(Student student) {
        if (student == null) throw new IllegalArgumentException("Student is required.");
        if (students.containsKey(student.getStudentId())) {
            throw new IllegalArgumentException("A student with this ID is already registered.");
        }
        students.put(student.getStudentId(), student);
    }

    public void addCourse(Course course) {
        if (course == null) throw new IllegalArgumentException("Course is required.");
        if (courses.containsKey(course.getCourseCode())) {
            throw new IllegalArgumentException("A course with this code already exists.");
        }
        courses.put(course.getCourseCode(), course);
    }

    public Student findStudent(String studentId) { return students.get(studentId); }
    public Course findCourse(String courseCode) { return courses.get(courseCode.toUpperCase()); }
    public Collection<Student> getStudents() { return students.values(); }
    public Collection<Course> getCourses() { return courses.values(); }

    public Enrollment enroll(String studentId, String courseCode) {
        Student student = findStudent(studentId);
        Course course = findCourse(courseCode);
        if (student == null) throw new IllegalArgumentException("Student ID was not found.");
        if (course == null) throw new IllegalArgumentException("Course code was not found.");
        for (Enrollment existing : student.getEnrollments()) {
            if (existing.getCourse().getCourseCode().equals(course.getCourseCode())) {
                throw new IllegalArgumentException("Student is already enrolled in this course.");
            }
        }
        Enrollment enrollment = new Enrollment(student, course);
        student.addEnrollment(enrollment);
        return enrollment;
    }

    public boolean withdraw(String studentId, String courseCode) {
        Student student = findStudent(studentId);
        if (student == null) return false;
        Enrollment match = null;
        for (Enrollment enrollment : student.getEnrollments()) {
            if (enrollment.getCourse().getCourseCode().equalsIgnoreCase(courseCode)) {
                match = enrollment;
                break;
            }
        }
        return match != null && student.removeEnrollment(match);
    }
    public boolean removeStudent(String studentId) {
    return students.remove(studentId) != null;
}
}
