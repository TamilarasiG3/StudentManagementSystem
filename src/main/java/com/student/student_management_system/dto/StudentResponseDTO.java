package com.student.student_management_system.dto;

public class StudentResponseDTO {

    private Long id;
    private String name;
    private String email;
    private int age;

    public Long getId() {
        return id;
    }

    public StudentResponseDTO setId(Long id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public StudentResponseDTO setName(String name) {
        this.name = name;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public StudentResponseDTO setEmail(String email) {
        this.email = email;
        return this;
    }

    public int getAge() {
        return age;
    }

    public StudentResponseDTO setAge(int age) {
        this.age = age;
        return this;
    }
}
