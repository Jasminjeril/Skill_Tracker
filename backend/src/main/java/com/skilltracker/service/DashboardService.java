package com.skilltracker.service;

import com.skilltracker.dto.AnalyticsDto;
import com.skilltracker.dto.DashboardResponseDto;
import com.skilltracker.dto.PlacementPredictionDto;
import com.skilltracker.dto.StudentSkillDto;
import com.skilltracker.exception.ResourceNotFoundException;
import com.skilltracker.model.User;
import com.skilltracker.repository.StudentSkillRepository;
import com.skilltracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudentSkillRepository studentSkillRepository;

    @Autowired
    private ResultService resultService;

    @Autowired
    private PlacementService placementService;

    public DashboardResponseDto getDashboardStats(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        List<StudentSkillDto> skills = studentSkillRepository.findByUser(user).stream()
                .map(ss -> StudentSkillDto.builder()
                        .id(ss.getId())
                        .skillId(ss.getSkill().getId())
                        .skillName(ss.getSkill().getName())
                        .proficiencyLevel(ss.getProficiencyLevel())
                        .build()).collect(Collectors.toList());

        AnalyticsDto analytics = resultService.getUserAnalytics(email);
        
        // Ensure accurate prediction based on the fresh data
        PlacementPredictionDto prediction = placementService.predictPlacement(email);

        return DashboardResponseDto.builder()
                .skills(skills)
                .averageScore(analytics.getAverageScore())
                .strongAreas(analytics.getStrongSkills())
                .weakAreas(analytics.getWeakSkills())
                .placementScore(prediction.getScore())
                .build();
    }
}
