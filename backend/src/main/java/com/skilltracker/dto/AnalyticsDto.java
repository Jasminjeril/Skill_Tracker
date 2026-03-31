package com.skilltracker.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class AnalyticsDto {
    private List<TestResultDto> testResults;
    private Double averageScore;
    private List<String> strongSkills;
    private List<String> weakSkills;
}
