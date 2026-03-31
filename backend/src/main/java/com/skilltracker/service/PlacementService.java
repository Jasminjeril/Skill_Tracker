package com.skilltracker.service;

import com.skilltracker.dto.PlacementPredictionDto;
import com.skilltracker.exception.ResourceNotFoundException;
import com.skilltracker.model.PlacementPrediction;
import com.skilltracker.model.StudentSkill;
import com.skilltracker.model.TestResult;
import com.skilltracker.model.User;
import com.skilltracker.repository.PlacementPredictionRepository;
import com.skilltracker.repository.StudentSkillRepository;
import com.skilltracker.repository.TestResultRepository;
import com.skilltracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlacementService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestResultRepository testResultRepository;

    @Autowired
    private StudentSkillRepository studentSkillRepository;

    @Autowired
    private PlacementPredictionRepository placementRepository;

    public PlacementPredictionDto predictPlacement(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        List<TestResult> results = testResultRepository.findByUser(user);
        List<StudentSkill> skills = studentSkillRepository.findByUser(user);

        double averageTestScore = results.stream()
                .mapToDouble(TestResult::getPercentage)
                .average()
                .orElse(0.0);

        // Simple mock logic based on averageTestScore and number of skills
        double score = Math.min(100.0, averageTestScore * 0.7 + skills.size() * 3.0);
        
        String predictedRole = "Software Engineer Trainee";
        String suggestions = "Focus on learning core data structures and algorithms.";

        if (score > 80) {
            predictedRole = "Senior Software Engineer";
            suggestions = "Excellent profile! Keep practicing system design.";
        } else if (score > 60) {
            predictedRole = "Software Engineer";
            suggestions = "Good profile. Build more practical projects to improve your score.";
        }

        Optional<PlacementPrediction> existing = placementRepository.findByUser(user);
        PlacementPrediction prediction;

        if (existing.isPresent()) {
            prediction = existing.get();
            prediction.setScore(score);
            prediction.setPredictedRole(predictedRole);
            prediction.setSuggestions(suggestions);
        } else {
            prediction = PlacementPrediction.builder()
                    .user(user)
                    .score(score)
                    .predictedRole(predictedRole)
                    .suggestions(suggestions)
                    .build();
        }

        placementRepository.save(prediction);

        return PlacementPredictionDto.builder()
                .score(score)
                .predictedRole(predictedRole)
                .suggestions(suggestions)
                .build();
    }
}
