package com.skilltracker.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class TestResultDto {
    private Long id;
    private String testTitle;
    private String skillName;
    private Integer score;
    private Integer totalMarks;
    private Double percentage;
    private LocalDateTime attemptedAt;
}
