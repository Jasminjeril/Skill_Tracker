package com.skilltracker.dto;

import lombok.Data;
import java.util.List;

@Data
public class TestSubmissionDto {
    private List<SubmitAnswerDto> answers;
}
