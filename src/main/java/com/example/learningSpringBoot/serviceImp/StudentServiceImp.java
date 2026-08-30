package com.example.learningSpringBoot.serviceImp;

import com.example.learningSpringBoot.dto.StudentRequestDTO;
import com.example.learningSpringBoot.dto.StudentResponseDTO;
import com.example.learningSpringBoot.dto.StudentUpdateDTO;
import com.example.learningSpringBoot.entity.StudentEntity;
import com.example.learningSpringBoot.service.NotificationService;
import com.example.learningSpringBoot.exception.DuplicateResourceException;
import com.example.learningSpringBoot.exception.ResourceNotFoundException;
import com.example.learningSpringBoot.mapper.StudentMapper;
import com.example.learningSpringBoot.repository.StudentRepository;
import com.example.learningSpringBoot.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImp implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final NotificationService notificationService;

    @Override
    public List<StudentResponseDTO> getAllStudents() {
            return studentRepository.findAll()
                    .stream()
                    .map(studentMapper::toStudentResponseDTO)
                    .toList();
    }

    @Override
    public StudentResponseDTO getStudentById(int id) {
        StudentEntity student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

        return studentMapper.toStudentResponseDTO(student);
    }

    @Override
    public StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO) {
        if (studentRepository.countByEmail(studentRequestDTO.getEmail()) > 0) {
                    throw new DuplicateResourceException("Student with email '" + studentRequestDTO.getEmail() + "' already exists");
        }
        StudentEntity studentEntity = studentMapper.toStudentEntity(studentRequestDTO);
        StudentEntity savedStudent = studentRepository.save(studentEntity);
        notificationService.sendStudentCreatedMessage(studentRequestDTO.getName());
        return studentMapper.toStudentResponseDTO(savedStudent);
    }
    @Override
    @Transactional
    public void deleteStudentById(int id) {
        studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        studentRepository.deleteById(id);
    }

    @Override
    @Transactional
    public StudentResponseDTO updateStudent(Integer id, StudentUpdateDTO studentUpdateDTO) {
        StudentEntity existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        studentMapper.updateStudentFromDTO(studentUpdateDTO, existingStudent);
        StudentEntity updatedStudent = studentRepository.save(existingStudent);
        return studentMapper.toStudentResponseDTO(updatedStudent);
    }

    @Override
    @Transactional
    public StudentResponseDTO partialUpdateStudent(Integer id, StudentUpdateDTO studentUpdateDTO) {
        StudentEntity existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        studentMapper.updateStudentFromDTO(studentUpdateDTO, existingStudent);
        StudentEntity updatedStudent = studentRepository.save(existingStudent);
        return studentMapper.toStudentResponseDTO(updatedStudent);
    }


}
