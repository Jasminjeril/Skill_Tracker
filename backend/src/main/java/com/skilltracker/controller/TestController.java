package com.skilltracker.controller;

import com.skilltracker.dto.QuestionDto;
import com.skilltracker.dto.TestDto;
import com.skilltracker.dto.TestResultDto;
import com.skilltracker.dto.TestSubmissionDto;
import com.skilltracker.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tests")
public class TestController {

    @Autowired
    private TestService testService;

    @GetMapping
    public ResponseEntity<List<TestDto>> getAllTests() {
        return ResponseEntity.ok(testService.getAllTests());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<TestDto> createTest(@RequestBody TestDto testDto) {
        return ResponseEntity.ok(testService.createTest(testDto));
    }

    @GetMapping("/{id}/questions")
    public ResponseEntity<List<QuestionDto>> getQuestions(@PathVariable Long id) {
        return ResponseEntity.ok(testService.getQuestionsForTest(id));
    }

    @PostMapping("/{id}/submit")
    public ResponseEntity<TestResultDto> submitTest(@PathVariable Long id, @RequestBody TestSubmissionDto submissionDto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        return ResponseEntity.ok(testService.submitTest(email, id, submissionDto));
    }
}
