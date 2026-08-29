package com.example.learningSpringBoot.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ErrorResponseDTO {
    private long timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    private String errorCode;
    private java.util.List<ErrorFieldsDTO> errors;
}