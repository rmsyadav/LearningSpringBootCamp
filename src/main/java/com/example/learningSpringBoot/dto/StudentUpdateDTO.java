package com.example.learningSpringBoot.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentUpdateDTO {

    private String name;
    private String email;
    private String mobNumber;
    private String schoolName;
    private LocalDate dob;
    private String rollNumber;
}
