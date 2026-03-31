package com.skilltracker.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class CertificationDto {
    private Long id;
    
    @NotBlank(message = "Certification name is required")
    private String name;
    
    private String issuer;
    private LocalDate issueDate;
}
