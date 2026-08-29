package com.example.learningSpringBoot.dto;

import com.example.learningSpringBoot.enums.studentEnums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponseDTO {
    private Integer id;
    private String name;
    private String email;
    private String mobNumber;
    private String schoolName;
    private LocalDate dob;
    private String rollNumber;
    private LocalDate createdAt;
    private LocalDate updatedAt;
    private Status status;
}
