package com.example.studentmanagement.dto;

import java.io.Serializable;

/**
 * Data Transfer Object for Student Creation/Update requests
 * Used to validate and transfer student data from client to server
 */
public class StudentRequestDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private String email;
    private String course;

    // Constructors
    public StudentRequestDTO() {
    }

    public StudentRequestDTO(String name, String email, String course) {
        this.name = name;
        this.email = email;
        this.course = course;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "StudentRequestDTO{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", course='" + course + '\'' +
                '}';
    }
}
