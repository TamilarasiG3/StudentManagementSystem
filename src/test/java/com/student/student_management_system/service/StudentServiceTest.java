package com.student.student_management_system.service;

import com.student.student_management_system.entity.Student;
import com.student.student_management_system.exception.StudentNotFoundException;
import com.student.student_management_system.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void getStudentById(){

        Student student = new Student();

        student.setId(1L);
        student.setName("Arun");
        student.setEmail("arun@gmail.com");
        student.setAge(20);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);

        assertEquals("Arun", result.getName());
        assertEquals("arun@gmail.com", result.getEmail());
        assertEquals(20,result.getAge());
    }

    @Test
    void getStudentById_shouldThrowException_whenStudentNotFound() {

        when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.getStudentById(999L)
        );
    }
    @Test
    void saveStudent_shouldCallRepository() {

        // Arrange
        Student student = new Student();
        student.setName("Priya");
        student.setEmail("priya@gmail.com");
        student.setAge(21);

        // Act
        studentService.saveStudent(student);

        // Assert
        verify(studentRepository).save(student);
    }
    @Test
    void updateStudent_shouldUpdateExistingStudent() {

        // Arrange
        Student existingStudent = new Student();

        existingStudent.setId(1L);
        existingStudent.setName("Arun");
        existingStudent.setEmail("arun@gmail.com");
        existingStudent.setAge(20);

        Student updatedStudent = new Student();
        updatedStudent.setName("Arun Kumar");
        updatedStudent.setEmail("arunkumar@gmail.com");
        updatedStudent.setAge(22);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(existingStudent));

        when(studentRepository.save(existingStudent))
                .thenReturn(existingStudent);

        // Act
        Student result = studentService.updateStudentById(1L, updatedStudent);

        // Assert
        assertEquals("Arun Kumar", result.getName());
        assertEquals("arunkumar@gmail.com", result.getEmail());
        assertEquals(22, result.getAge());

        verify(studentRepository).save(existingStudent);
    }
    @Test
    void deleteStudent_shouldDelete(){

        Student student = new Student();

        student.setId(1L);
        student.setName("Arun");
        student.setEmail("arun@gmail.com");
        student.setAge(20);


        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));


        studentService.deleteStudent(1L);

        verify(studentRepository).delete(student);
    }
    @Test
    void deleteStudent_shouldThrowException_whenStudentNotFound() {

        // Arrange
        when(studentRepository.findById(999L))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(
                StudentNotFoundException.class,
                () -> studentService.deleteStudent(999L)
        );
    }

    @Test
    void getStudentWithPagination_Page(){
        Student student = new Student();

        student.setId(1L);
        student.setName("Arun");
        student.setEmail("arun@gmail.com");
        student.setAge(20);

        Pageable pageable = PageRequest.of(0,5);

        Page<Student> expectedPage = new
                PageImpl<>(List.of(student), pageable,1);

        when(studentRepository.findAll(pageable))
                .thenReturn(expectedPage);
        // Act
        Page<Student> result =
                studentService.getStudentsWithPagination(pageable);
        // Assert
        assertEquals(1, result.getTotalElements());
        assertEquals("Arun", result.getContent().get(0).getName());

        verify(studentRepository).findAll(pageable);
    }
    @Test
    void getStudentSorted_shouldReturnStudentSort(){

        Student student1 = new Student();
        student1.setId(1L);
        student1.setName("Arun");
        student1.setEmail("arun@gmail.com");
        student1.setAge(22);

        Student student2 = new Student();
        student2.setId(2L);
        student2.setName("abc");
        student2.setEmail("abc@gmail.com");
        student2.setAge(23);

        Sort sort = Sort.by("name").ascending();

        List<Student> expectedStudents = List
                .of(student1, student2);

        when(studentRepository.findAll(sort))
                .thenReturn(expectedStudents);

        List<Student> result = studentService
                .getStudentsSorted("name", "asc");

        assertEquals(2, result.size());
        assertEquals("Arun", result.get(0).getName());
        assertEquals("abc",result.get(1).getName());

        verify(studentRepository).findAll(sort);
    }
    @Test
    void searchStudentsByName_shouldReturnMatchingStudents() {

        // Arrange
        Student student = new Student();

        student.setId(1L);
        student.setName("Arun Kumar");
        student.setEmail("arun@gmail.com");
        student.setAge(20);

        List<Student> expectedStudents = List.of(student);

        when(studentRepository.findByNameContainingIgnoreCase("Arun"))
                .thenReturn(expectedStudents);
        // Act
        List<Student> result =
                studentService.searchStudentsByName("Arun");
        // Assert
        assertEquals(1, result.size());
        assertEquals("Arun Kumar", result.get(0).getName());
        // Verify
        verify(studentRepository)
                .findByNameContainingIgnoreCase("Arun");
    }
    @Test
    void getStudentsByAge_shouldReturnMatchingStudents() {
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
        student2.setAge(20);

        List<Student> expectedStudents = List.of(student1, student2);

        when(studentRepository.findByAge(20))
                .thenReturn(expectedStudents);

        // Act
        List<Student> result = studentService.getStudentsByAge(20);

        // Assert
        assertEquals(2, result.size());
        assertEquals(20, result.get(0).getAge());
        assertEquals(20, result.get(1).getAge());

        // Verify
        verify(studentRepository).findByAge(20);
    }
    @Test
    void getStudentsByAgeRange_shouldReturnMatchingStudents() {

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
        student2.setAge(22);

        List<Student> expectedStudents = List.of(student1, student2);

        when(studentRepository.findByAgeBetween(18, 22))
                .thenReturn(expectedStudents);

        // Act
        List<Student> result =
                studentService.getStudentsByAgeRange(18, 22);

        // Assert
        assertEquals(2, result.size());
        assertEquals(20, result.get(0).getAge());
        assertEquals(22, result.get(1).getAge());

        // Verify
        verify(studentRepository).findByAgeBetween(18, 22);
    }
}