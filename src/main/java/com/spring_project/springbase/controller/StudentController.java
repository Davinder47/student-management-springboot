package com.spring_project.springbase.controller;

import com.spring_project.springbase.entity.Student;
import com.spring_project.springbase.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Marks this class as a controller that handles REST requests
@RequestMapping("/students") // All endpoints in this class will start with "/students"
public class StudentController {

    @Autowired // This is Dependency Injection: Spring automatically provides us with an instance of StudentRepository
    private StudentRepository studentRepository;

    // CREATE a new student
    // Handles POST requests to /students
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    // READ all students
    // Handles GET requests to /students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // READ a single student by their ID
    // Handles GET requests to /students/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .map(student -> ResponseEntity.ok().body(student))
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE a student's details
    // Handles PUT requests to /students/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        return studentRepository.findById(id)
                .map(student -> {
                    student.setName(studentDetails.getName());
                    student.setEmail(studentDetails.getEmail());
                    student.setAge(studentDetails.getAge());
                    Student updatedStudent = studentRepository.save(student);
                    return ResponseEntity.ok().body(updatedStudent);
                }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE a student
    // Handles DELETE requests to /students/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        return studentRepository.findById(id)
                .map(student -> {
                    studentRepository.delete(student);
                    return ResponseEntity.ok().build();
                }).orElse(ResponseEntity.notFound().build());
    }
}
