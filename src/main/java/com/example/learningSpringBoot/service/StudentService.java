package com.example.learningSpringBoot.service;

import com.example.learningSpringBoot.dto.StudentRequestDTO;
import com.example.learningSpringBoot.dto.StudentResponseDTO;
import com.example.learningSpringBoot.dto.StudentUpdateDTO;

import java.util.List;

public interface StudentService {

    List<StudentResponseDTO> getAllStudents();

    StudentResponseDTO getStudentById(int id);
    StudentResponseDTO createStudent(StudentRequestDTO student);
    void deleteStudentById(int id);
    StudentResponseDTO updateStudent(Integer id, StudentUpdateDTO student);
    StudentResponseDTO partialUpdateStudent(Integer id, StudentUpdateDTO student);
}
