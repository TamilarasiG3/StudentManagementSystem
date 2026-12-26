package com.student.student_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class StudentRequestDto {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Enter the mail")
    @Email(message = "Enter the valid mail")
    private String email;

    @Min(value = 5, message = "Age above 5")
    @Max(value = 100, message = "Age below 100")
    private int age;

    public String getName() {
        return name;
    }

    public StudentRequestDto setName(String name) {
        this.name = name;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public StudentRequestDto setEmail(String email) {
        this.email = email;
        return this;
    }

    public int getAge() {
        return age;
    }

    public StudentRequestDto setAge(int age) {
        this.age = age;
        return this;
    }

}
