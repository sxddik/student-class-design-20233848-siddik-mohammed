package com.siddik.studentmanagement;

/** A course offered by the university. */
public class Course {
    private final String courseCode;
    private final String title;
    private final int credits;

    public Course(String courseCode, String title, int credits) {
        this.courseCode = Person.requireText(courseCode, "Course code").toUpperCase();
        this.title = Person.requireText(title, "Course title");
        if (credits <= 0) throw new IllegalArgumentException("Credits must be greater than zero.");
        this.credits = credits;
    }

    public String getCourseCode() { return courseCode; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }

    @Override
    public String toString() { return courseCode + " - " + title + " (" + credits + " credits)"; }
}
