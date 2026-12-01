package com.siddik.studentmanagement;

/** Common details shared by people in the system. */
public abstract class Person {
    private final String firstName;
    private final String lastName;
    private String email;

    protected Person(String firstName, String lastName, String email) {
        this.firstName = requireText(firstName, "First name");
        this.lastName = requireText(lastName, "Last name");
        this.email = requireText(email, "Email");
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getFullName() { return firstName + " " + lastName; }

    public void setEmail(String email) {
        this.email = requireText(email, "Email");
    }

    protected static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }
}
