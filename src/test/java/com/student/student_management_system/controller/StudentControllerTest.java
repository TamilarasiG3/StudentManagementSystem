package com.student.student_management_system.controller;

import com.student.student_management_system.dto.StudentRequestDto;
import com.student.student_management_system.exception.GlobalExceptionHandler;
import com.student.student_management_system.exception.StudentNotFoundException;
import com.student.student_management_system.mapper.StudentMapper;
import com.student.student_management_system.service.StudentService;
import java.util.List;
import org.springframework.http.MediaType;

import static org.mockito.ArgumentMatchers.any;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import com.student.student_management_system.entity.Student;
import com.student.student_management_system.dto.StudentResponseDTO;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @Mock
    private StudentMapper studentMapper;

    @InjectMocks
    private StudentController studentController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(studentController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }
    //GET BY ID
    @Test
    void getStudentById_shouldReturnStudent() throws Exception {
        // Arrange
        Student student = new Student();
        student.setId(1L);
        student.setName("Arun");
        student.setEmail("arun@gmail.com");
        student.setAge(20);

        StudentResponseDTO response = new StudentResponseDTO();
        response.setId(1L);
        response.setName("Arun");
        response.setEmail("arun@gmail.com");
        response.setAge(20);
        when(studentService.getStudentById(1L))
                .thenReturn(student);

        when(studentMapper.toResponseDto(student))
                .thenReturn(response);

        // Act and Assert
        mockMvc.perform(get("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Arun"))
                .andExpect(jsonPath("$.email").value("arun@gmail.com"));
    }
    //GET
    @Test
    void getAllStudents_shouldReturnStudentList() throws Exception {

        // Arrange
        Student student1 = new Student();
        student1.setId(1L);
        student1.setName("Arun");
        student1.setEmail("arun@gmail.com");
        student1.setAge(20);

        Student student2 = new Student();
        student2.setId(2L);
        student2.setName("Bala");
        student2.setEmail("bala@gmail.com");
        student2.setAge(21);

        StudentResponseDTO response1 = new StudentResponseDTO();
        response1.setId(1L);
        response1.setName("Arun");
        response1.setEmail("arun@gmail.com");
        response1.setAge(20);

        StudentResponseDTO response2 = new StudentResponseDTO();
        response2.setId(2L);
        response2.setName("Bala");
        response2.setEmail("bala@gmail.com");
        response2.setAge(21);

        List<Student> students = List.of(student1, student2);

        when(studentService.getAllStudents())
                .thenReturn(students);

        when(studentMapper.toResponseDto(student1))
                .thenReturn(response1);

        when(studentMapper.toResponseDto(student2))
                .thenReturn(response2);

        // Act and Assert
        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Arun"))
                .andExpect(jsonPath("$[1].name").value("Bala"));
    }
    //POST
    @Test
    void saveStudent_shouldReturnCreatedStudent() throws Exception {
        // Arrange
        StudentRequestDto request = new StudentRequestDto();
        request.setName("Arun");
        request.setEmail("arun@gmail.com");
        request.setAge(20);

        Student student = new Student();
        student.setId(1L);
        student.setName("Arun");
        student.setEmail("arun@gmail.com");
        student.setAge(20);

        StudentResponseDTO response = new StudentResponseDTO();
        response.setId(1L);
        response.setName("Arun");
        response.setEmail("arun@gmail.com");
        response.setAge(20);

        when(studentMapper.toEntity(any(StudentRequestDto.class)))
                .thenReturn(student);

        when(studentService.saveStudent(student))
                .thenReturn(student);

        when(studentMapper.toResponseDto(student))
                .thenReturn(response);

        // Act and Assert
        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "name": "arun",
                                "email": "arun@gmail.com",
                                "age": 20
                            }
                            """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Arun"))
                .andExpect(jsonPath("$.email").value("arun@gmail.com"));
    }
    //PUT
    @Test
    void updateStudentShouldUpdateStudent() throws Exception{

        Student student = new Student();
        student.setId(1L);
        student.setName("Arun updated");
        student.setEmail("arun@gmail.com");
        student.setAge(22);

        StudentResponseDTO response = new StudentResponseDTO();
        response.setId(1L);
        response.setName("Arun updated");
        response.setEmail("arun@gmail.com");
        response.setAge(22);

        when(studentMapper.toEntity(any(StudentRequestDto.class)))
                .thenReturn(student);
        when(studentService.updateStudentById(1L,student))
                .thenReturn(student);
        when(studentMapper.toResponseDto(student))
                .thenReturn(response);

        mockMvc.perform(put("/students/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                         "name": "Arun updated",
                         "email": "arun@gmail.com",
                         "age": 22
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Arun updated"))
                .andExpect(jsonPath("$.email").value("arun@gmail.com"))
                .andExpect(jsonPath("$.age").value(22));
    }
    //DELETE
    @Test
    void deleteStudent_shouldReturnNoContent() throws Exception {
        // Arrange
        doNothing().when(studentService).deleteStudent(1L);
        // Act and Assert
        mockMvc.perform(delete("/students/delete/1"))
                .andExpect(status().isNoContent());
        // Verify
        verify(studentService).deleteStudent(1L);
    }
    //NOT FOUND 404
    @Test
    void getStudentById_shouldReturnNotFound() throws Exception {

        // Arrange
        when(studentService.getStudentById(999L))
                .thenThrow(new StudentNotFoundException("Student not found"));

        // Act and Assert
        mockMvc.perform(get("/students/999"))
                .andExpect(status().isNotFound());
    }

}