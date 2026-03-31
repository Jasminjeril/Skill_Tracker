package com.skilltracker.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SkillDto {
    private Long id;
    
    @NotBlank(message = "Skill name is required")
    private String name;
    
    private String category;
}
