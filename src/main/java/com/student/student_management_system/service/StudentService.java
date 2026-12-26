package com.student.student_management_system.service;

import com.student.student_management_system.entity.Student;
import com.student.student_management_system.exception.StudentNotFoundException;
import com.student.student_management_system.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.crypto.spec.OAEPParameterSpec;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }
    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
    public Student getStudentById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(()->
                new StudentNotFoundException("Student" + id +"not found"));
    }
    public Student updateStudentById(Long id, Student updateStudent){
        Student existingStudent = studentRepository.findById(id)
                        .orElseThrow(()->
                                new StudentNotFoundException(
                                        "Student" + id + "not found"));
            existingStudent.setName(updateStudent.getName());
            existingStudent.setEmail(updateStudent.getEmail());
            existingStudent.setAge(updateStudent.getAge());
            return studentRepository.save(existingStudent);

    }
    public void deleteStudent(Long id) {
        Student student =studentRepository.findById(id)
                .orElseThrow(()->
                        new StudentNotFoundException(
                                "Student "+id+" not found "
                        ));
        studentRepository.delete(student);
    }
    public Page<Student> getStudentsWithPagination(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }

    public List<Student> getStudentsSorted(String field, String direction){
        Sort sort = direction.equalsIgnoreCase("desc")
                 ? Sort.by(field).descending()
                 : Sort.by(field).ascending();

        return studentRepository.findAll(sort);
    }
    public List<Student> searchStudentByName(String name){
        return studentRepository.findByNameContainingIgnoreCase(name);
    }
    public List<Student> findByAge(int age){
        return studentRepository.findByAge(age);
    }
    public List<Student> getStudentsByAgeRange(int minAge, int maxAge) {
        return studentRepository.findByAgeBetween(minAge, maxAge);
    }

    public List<Student> getStudentSorted(String field, String direction){
        Sort sort = direction.equals("desc")
                ? Sort.by(field).descending()
                : Sort.by(field).ascending();
        return studentRepository.findAll(sort);
    }
    public List<Student> searchStudentsByName(String name){
        return studentRepository.findByNameContainingIgnoreCase(name);
    }
    public List<Student> getStudentsByAge(int age) {
        return studentRepository.findByAge(age);
    }

}