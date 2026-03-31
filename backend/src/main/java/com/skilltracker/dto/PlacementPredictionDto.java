package com.skilltracker.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PlacementPredictionDto {
    private Double score; // 0-100
    private String predictedRole;
    private String suggestions;
}
