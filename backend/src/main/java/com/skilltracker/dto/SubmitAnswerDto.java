package com.skilltracker.dto;

import lombok.Data;

@Data
public class SubmitAnswerDto {
    private Long questionId;
    private String selectedOption; // A, B, C, D
}
