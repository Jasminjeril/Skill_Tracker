package com.skilltracker.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class DashboardResponseDto {
    private List<StudentSkillDto> skills;
    private Double averageScore;
    private List<String> strongAreas;
    private List<String> weakAreas;
    private Double placementScore;
}
