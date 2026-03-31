package com.skilltracker.controller;

import com.skilltracker.dto.ResumeDto;
import com.skilltracker.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @PostMapping("/generate")
    public ResponseEntity<ResumeDto> generateResume(@RequestBody Map<String, String> payload) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String summary = payload.getOrDefault("summary", "");
        String template = payload.getOrDefault("template", "STANDARD");
        return ResponseEntity.ok(resumeService.generateResumeParameters(auth.getName(), summary, template));
    }

    @GetMapping("/download")
    public ResponseEntity<ResumeDto> downloadResume() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.ok(resumeService.getResume(auth.getName()));
    }
}
