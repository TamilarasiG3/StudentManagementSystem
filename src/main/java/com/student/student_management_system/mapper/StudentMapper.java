package com.student.student_management_system.mapper;


import com.student.student_management_system.dto.StudentRequestDto;
import com.student.student_management_system.dto.StudentResponseDTO;
import com.student.student_management_system.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentRequestDto dto){
        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());
        return student;
    }

    public StudentResponseDTO toResponseDto(Student student){

        StudentResponseDTO dto = new StudentResponseDTO();

        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());
        return dto;
    }
}
