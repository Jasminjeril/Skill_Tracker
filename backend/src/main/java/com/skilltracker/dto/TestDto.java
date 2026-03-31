package com.skilltracker.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class TestDto {
    private Long id;
    private String title;
    private Long skillId;
    private String skillName;
    private Integer duration;
    private String difficulty;
    private LocalDateTime createdAt;
    private List<QuestionDto> questions;
}
