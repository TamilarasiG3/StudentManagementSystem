package com.student.student_management_system.controller;

import com.student.student_management_system.dto.StudentRequestDto;
import com.student.student_management_system.dto.StudentResponseDTO;
import com.student.student_management_system.entity.Student;
import com.student.student_management_system.mapper.StudentMapper;
import com.student.student_management_system.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final StudentMapper studentMapper;


    public StudentController(StudentService studentService, StudentMapper studentMapper) {
        this.studentService = studentService;
        this.studentMapper = studentMapper;
    }
    @PostMapping
    public ResponseEntity<StudentResponseDTO> addStudent(
            @Valid @RequestBody StudentRequestDto dto){
        Student student = studentMapper.toEntity(dto);

        Student savedStudent = studentService.saveStudent(student);

        StudentResponseDTO studentResponseDTO = studentMapper.toResponseDto(savedStudent);

        return new ResponseEntity<>(studentResponseDTO, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents(){
        List<Student> students = studentService.getAllStudents();

        List<StudentResponseDTO> response = students.stream()
                .map(studentMapper::toResponseDto)//.map(student -> studentMapper.toResponseDTO(student))
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(
            @PathVariable Long id) {

        Student student = studentService.getStudentById(id);

        StudentResponseDTO responseDTO =
                studentMapper.toResponseDto(student);

        return ResponseEntity.ok(responseDTO);
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDto requestDTO) {

        Student student = studentMapper.toEntity(requestDTO);

        Student updatedStudent = studentService.updateStudentById(id, student);

        return ResponseEntity.ok(studentMapper.toResponseDto(updatedStudent));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page")
    public ResponseEntity<Page<StudentResponseDTO>> getStudentsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }

        Pageable pageable = PageRequest.of(page, size);

        Page<Student> students =
                studentService.getStudentsWithPagination(pageable);

        Page<StudentResponseDTO> response =
                students.map(studentMapper::toResponseDto);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/sort")
    public ResponseEntity<List<StudentResponseDTO>> getStudentSorted(
            @RequestParam String field,
            @RequestParam String direction
    ){
        List<Student> students = studentService.getStudentsSorted(field,direction);

        List<StudentResponseDTO> response = students.stream()
                .map(studentMapper::toResponseDto)
                .toList();

        return ResponseEntity.ok(response);
    }
    @GetMapping("/search")
    public ResponseEntity<List<StudentResponseDTO>> searchStudentByName(
            @RequestParam String name){

        List<Student> students = studentService.searchStudentByName(name);

        List<StudentResponseDTO> response = students.stream()
                .map(studentMapper::toResponseDto)
                .toList();

        return ResponseEntity.ok(response);
    }
    @GetMapping("/age")
    public ResponseEntity<List<StudentResponseDTO>> getStudentByAge(
            @RequestParam int age
    ){
        List<Student> students = studentService.findByAge(age);

        List<StudentResponseDTO> response = students.stream()
                .map(studentMapper::toResponseDto)
                .toList();

        return ResponseEntity.ok(response);
    }
    @GetMapping("/age-range")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsByAgeRange(
            @RequestParam int minAge,
            @RequestParam int maxAge) {
        if (minAge > maxAge) {
            throw new IllegalArgumentException("Minimum age cannot exceed maximum age");
        }

        List<Student> students =
                studentService.getStudentsByAgeRange(minAge, maxAge);

        List<StudentResponseDTO> response = students.stream()
                .map(studentMapper::toResponseDto)
                .toList();

        return ResponseEntity.ok(response);
    }
}
