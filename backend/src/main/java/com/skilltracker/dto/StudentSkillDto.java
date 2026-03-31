package com.skilltracker.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StudentSkillDto {
    private Long id;
    private Long skillId;
    private String skillName;
    
    @NotBlank(message = "Proficiency level is required")
    private String proficiencyLevel;
}
