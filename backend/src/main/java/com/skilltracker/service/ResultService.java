package com.skilltracker.service;

import com.skilltracker.dto.AnalyticsDto;
import com.skilltracker.dto.TestResultDto;
import com.skilltracker.exception.ResourceNotFoundException;
import com.skilltracker.model.TestResult;
import com.skilltracker.model.User;
import com.skilltracker.repository.TestResultRepository;
import com.skilltracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ResultService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestResultRepository testResultRepository;

    public AnalyticsDto getUserAnalytics(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        List<TestResult> results = testResultRepository.findByUserWithTestAndSkill(user);

        List<TestResultDto> resultDtos = results.stream().map(r -> TestResultDto.builder()
                .id(r.getId())
                .testTitle(r.getTest().getTitle())
                .skillName(r.getTest().getSkill().getName())
                .score(r.getScore())
                .totalMarks(r.getTotalMarks())
                .percentage(r.getPercentage())
                .attemptedAt(r.getAttemptedAt())
                .build()).collect(Collectors.toList());

        double averageScore = results.stream()
                .mapToDouble(TestResult::getPercentage)
                .average()
                .orElse(0.0);

        Map<String, Double> skillAverages = results.stream()
                .collect(Collectors.groupingBy(
                        r -> r.getTest().getSkill().getName(),
                        Collectors.averagingDouble(TestResult::getPercentage)
                ));

        List<String> strongSkills = skillAverages.entrySet().stream()
                .filter(entry -> entry.getValue() >= 70.0)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        List<String> weakSkills = skillAverages.entrySet().stream()
                .filter(entry -> entry.getValue() < 70.0)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        return AnalyticsDto.builder()
                .testResults(resultDtos)
                .averageScore(averageScore)
                .strongSkills(strongSkills)
                .weakSkills(weakSkills)
                .build();
    }
}
