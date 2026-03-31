package com.skilltracker.service;

import com.skilltracker.dto.UserProfileDto;
import com.skilltracker.exception.ResourceNotFoundException;
import com.skilltracker.model.User;
import com.skilltracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserProfileDto getUserProfile(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return UserProfileDto.builder()
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .college(user.getCollege())
                .branch(user.getBranch())
                .graduationYear(user.getGraduationYear())
                .role(user.getRole().name())
                .build();
    }

    public UserProfileDto updateUserProfile(String email, UserProfileDto dto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (dto.getName() != null) user.setName(dto.getName());
        if (dto.getPhone() != null) user.setPhone(dto.getPhone());
        if (dto.getCollege() != null) user.setCollege(dto.getCollege());
        if (dto.getBranch() != null) user.setBranch(dto.getBranch());
        if (dto.getGraduationYear() != null) user.setGraduationYear(dto.getGraduationYear());

        user = userRepository.save(user);

        return UserProfileDto.builder()
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .college(user.getCollege())
                .branch(user.getBranch())
                .graduationYear(user.getGraduationYear())
                .role(user.getRole().name())
                .build();
    }
}
