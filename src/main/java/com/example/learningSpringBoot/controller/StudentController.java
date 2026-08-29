package com.example.learningSpringBoot.controller;

import com.example.learningSpringBoot.dto.StudentRequestDTO;
import com.example.learningSpringBoot.dto.StudentResponseDTO;
import com.example.learningSpringBoot.dto.StudentUpdateDTO;
import com.example.learningSpringBoot.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/students")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getStudents() {
        List<StudentResponseDTO> students = studentService.getAllStudents();
        return ResponseEntity.ok().body(students);
    }
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable int id) {
        StudentResponseDTO student = studentService.getStudentById(id);
        return ResponseEntity.ok().body(student);
    }
    @PostMapping
    public ResponseEntity<StudentResponseDTO> addStudent(@RequestBody @Validated StudentRequestDTO student) {
        StudentResponseDTO studentRequestDTO = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentRequestDTO);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(@PathVariable Integer id, @RequestBody StudentUpdateDTO student) {
        StudentResponseDTO updatedStudent = studentService.updateStudent(id, student);
        return ResponseEntity.ok().body(updatedStudent);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> partialUpdateStudent(@PathVariable Integer id, @RequestBody StudentUpdateDTO student) {
        StudentResponseDTO updatedStudent = studentService.partialUpdateStudent(id, student);
        return ResponseEntity.ok().body(updatedStudent);
    }

}
