
package com.siddik.studentmanagement;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

// A simple HTTP API for managing student records.
public class StudentApiServer {

    private static final StudentRegistry registry = new StudentRegistry();

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8080), 0);

        server.createContext("/students",
                StudentApiServer::handleRequest);

        server.setExecutor(null);
        server.start();

        System.out.println("Student API is running!");
        System.out.println("Address: http://localhost:8080/students");
        System.out.println("Press Ctrl+C to stop the server.");
    }

    private static void handleRequest(HttpExchange exchange)
            throws IOException {

        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();

        try {

            if (method.equals("GET")) {

                if (path.equals("/students")) {
                    StringBuilder result = new StringBuilder();

                    for (Student student : registry.getStudents()) {
                        result.append(formatStudent(student))
                                .append("\n");
                    }

                    sendResponse(exchange, 200, result.toString());

                } else {
                    String studentId = path.substring(
                            "/students/".length());

                    Student student = registry.findStudent(studentId);

                    if (student == null) {
                        sendResponse(exchange, 404,
                                "Student not found.");
                    } else {
                        sendResponse(exchange, 200,
                                formatStudent(student));
                    }
                }

            } else if (method.equals("POST")) {

                Map<String, String> data = readFormData(exchange);

                Student student = new Student(
                        data.get("firstName"),
                        data.get("lastName"),
                        data.get("email"),
                        data.get("studentId")
                );

                registry.addStudent(student);

                sendResponse(exchange, 201,
                        "Student added successfully.");

            } else if (method.equals("PUT")) {

                String studentId = path.substring(
                        "/students/".length());

                Student student = registry.findStudent(studentId);

                if (student == null) {
                    sendResponse(exchange, 404,
                            "Student not found.");
                    return;
                }

                Map<String, String> data = readFormData(exchange);

                student.setEmail(data.get("email"));

                sendResponse(exchange, 200,
                        "Student updated successfully.");

            } else if (method.equals("DELETE")) {

                String studentId = path.substring(
                        "/students/".length());

                boolean removed = registry.removeStudent(studentId);

                if (removed) {
                    sendResponse(exchange, 200,
                            "Student deleted successfully.");
                } else {
                    sendResponse(exchange, 404,
                            "Student not found.");
                }

            } else {

                sendResponse(exchange, 405,
                        "Method not allowed.");
            }

        } catch (IllegalArgumentException | NullPointerException e) {

            sendResponse(exchange, 400,
                    "Request error: " + e.getMessage());

        } catch (Exception e) {

            sendResponse(exchange, 500,
                    "Server error: " + e.getMessage());
        }
    }

    // Converts a student record into a simple tab-separated response.
    private static String formatStudent(Student student) {

        return student.getStudentId() + "\t"
                + student.getFirstName() + "\t"
                + student.getLastName() + "\t"
                + student.getEmail();
    }

    // Reads information sent through POST and PUT requests.
    private static Map<String, String> readFormData(
            HttpExchange exchange) throws IOException {

        String body = new String(
                exchange.getRequestBody().readAllBytes(),
                StandardCharsets.UTF_8);

        Map<String, String> data = new LinkedHashMap<>();

        for (String item : body.split("&")) {

            String[] parts = item.split("=", 2);

            if (parts.length == 2) {
                data.put(
                        URLDecoder.decode(parts[0],
                                StandardCharsets.UTF_8),
                        URLDecoder.decode(parts[1],
                                StandardCharsets.UTF_8)
                );
            }
        }

        return data;
    }

    // Sends the response back to the client.
    private static void sendResponse(
            HttpExchange exchange,
            int status,
            String message) throws IOException {

        byte[] response = message.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type", "text/plain; charset=UTF-8");

        exchange.sendResponseHeaders(status, response.length);

        try (var output = exchange.getResponseBody()) {
            output.write(response);
        }
    }
}
