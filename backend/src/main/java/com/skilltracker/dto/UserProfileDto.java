package com.skilltracker.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserProfileDto {
    private String name;
    private String email;
    private String phone;
    private String college;
    private String branch;
    private Integer graduationYear;
    private String role;
}
