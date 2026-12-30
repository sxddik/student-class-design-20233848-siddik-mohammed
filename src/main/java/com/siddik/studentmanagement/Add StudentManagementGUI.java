
package com.siddik.studentmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

// A simple GUI for the Student Management System.
public class StudentManagementGUI extends JFrame {

    private static final String API_URL =
            "http://localhost:8080/students";

    private final HttpClient client = HttpClient.newHttpClient();

    private JTextField idField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField emailField;

    private JTable studentTable;
    private DefaultTableModel tableModel;

    public StudentManagementGUI() {

        setTitle("Student Management System");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createInterface();
        loadStudents();
    }

    private void createInterface() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15));

        JLabel heading = new JLabel(
                "Student Management System",
                SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(heading, BorderLayout.NORTH);

        // Student information form.
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        idField = new JTextField();
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        emailField = new JTextField();

        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("First Name:"));
        formPanel.add(firstNameField);

        formPanel.add(new JLabel("Last Name:"));
        formPanel.add(lastNameField);

        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);

        // Buttons for student operations.
        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update Email");
        JButton deleteButton = new JButton("Delete Student");
        JButton refreshButton = new JButton("Refresh List");

        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        refreshButton.addActionListener(e -> loadStudents());

        JPanel buttonPanel = new JPanel(new FlowLayout());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        tableModel = new DefaultTableModel(
                new String[]{"Student ID", "First Name",
                        "Last Name", "Email"}, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        studentTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                int row = studentTable.getSelectedRow();

                if (row >= 0) {
                    idField.setText(
                            tableModel.getValueAt(row, 0).toString());

                    firstNameField.setText(
                            tableModel.getValueAt(row, 1).toString());

                    lastNameField.setText(
                            tableModel.getValueAt(row, 2).toString());

                    emailField.setText(
                            tableModel.getValueAt(row, 3).toString());
                }
            }
        });

        mainPanel.add(topPanel, BorderLayout.CENTER);

        mainPanel.add(new JScrollPane(studentTable),
                BorderLayout.SOUTH);

        add(mainPanel);
    }

    // Adds a new student using the POST method.
    private void addStudent() {

        try {
            String data = "studentId=" + encode(idField.getText())
                    + "&firstName=" + encode(firstNameField.getText())
                    + "&lastName=" + encode(lastNameField.getText())
                    + "&email=" + encode(emailField.getText());

            sendRequest("POST", API_URL, data);

            JOptionPane.showMessageDialog(this,
                    "Student added successfully!");

            clearFields();
            loadStudents();

        } catch (Exception e) {
            showError(e);
        }
    }

    // Updates the student's email using PUT.
    private void updateStudent() {

        try {
            String id = idField.getText().trim();

            if (id.isEmpty()) {
                throw new IllegalArgumentException(
                        "Please select a student first.");
            }

            String data = "email=" + encode(emailField.getText());

            sendRequest("PUT",
                    API_URL + "/" + encode(id), data);

            JOptionPane.showMessageDialog(this,
                    "Student updated successfully!");

            loadStudents();

        } catch (Exception e) {
            showError(e);
        }
    }

    // Deletes a student using the DELETE method.
    private void deleteStudent() {

        try {
            String id = idField.getText().trim();

            if (id.isEmpty()) {
                throw new IllegalArgumentException(
                        "Please select a student first.");
            }

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this student?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice != JOptionPane.YES_OPTION) {
                return;
            }

            sendRequest("DELETE",
                    API_URL + "/" + encode(id), null);

            JOptionPane.showMessageDialog(this,
                    "Student deleted successfully!");

            clearFields();
            loadStudents();

        } catch (Exception e) {
            showError(e);
        }
    }

    // Gets all student records using the GET method.
    private void loadStudents() {

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());

            checkResponse(response);

            tableModel.setRowCount(0);

            String result = response.body();

            if (!result.isBlank()) {

                for (String line : result.split("\\R")) {

                    String[] student = line.split("\t", -1);

                    if (student.length == 4) {
                        tableModel.addRow(student);
                    }
                }
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    // Sends HTTP requests to the Student API.
    private void sendRequest(
            String method, String url, String data) throws Exception {

        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(url));

        if (method.equals("POST") || method.equals("PUT")) {

            builder.header("Content-Type",
                    "application/x-www-form-urlencoded");

            builder.method(method,
                    HttpRequest.BodyPublishers.ofString(data));

        } else if (method.equals("DELETE")) {

            builder.DELETE();

        } else {
            throw new IllegalArgumentException(
                    "Unsupported request method.");
        }

        HttpResponse<String> response = client.send(
                builder.build(),
                HttpResponse.BodyHandlers.ofString());

        checkResponse(response);
    }

    private void checkResponse(HttpResponse<String> response) {

        if (response.statusCode() < 200
                || response.statusCode() >= 300) {

            throw new IllegalStateException(
                    "API error (" + response.statusCode()
                            + "): " + response.body());
        }
    }

    private String encode(String value) {

        return URLEncoder.encode(
                value.trim(), StandardCharsets.UTF_8);
    }

    private void clearFields() {

        idField.setText("");
        firstNameField.setText("");
        lastNameField.setText("");
        emailField.setText("");
    }

    private void showError(Exception e) {

        JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            StudentManagementGUI gui =
                    new StudentManagementGUI();

            gui.setVisible(true);
        });
    }
}
