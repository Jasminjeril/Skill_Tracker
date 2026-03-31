package com.skilltracker.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ResumeDto {
    private String name;
    private String email;
    private String phone;
    private String college;
    private String branch;
    private Integer graduationYear;
    private String summary;
    private List<StudentSkillDto> skills;
    private List<ProjectDto> projects;
    private List<CertificationDto> certifications;
}
