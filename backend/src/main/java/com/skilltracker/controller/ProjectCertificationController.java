package com.skilltracker.controller;

import com.skilltracker.dto.CertificationDto;
import com.skilltracker.dto.ProjectDto;
import com.skilltracker.service.ProjectCertificationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProjectCertificationController {

    @Autowired
    private ProjectCertificationService pcService;

    @GetMapping("/projects")
    public ResponseEntity<List<ProjectDto>> getProjects() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.ok(pcService.getProjects(auth.getName()));
    }

    @PostMapping("/projects")
    public ResponseEntity<ProjectDto> addProject(@Valid @RequestBody ProjectDto dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.ok(pcService.addProject(auth.getName(), dto));
    }

    @GetMapping("/certifications")
    public ResponseEntity<List<CertificationDto>> getCertifications() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.ok(pcService.getCertifications(auth.getName()));
    }

    @PostMapping("/certifications")
    public ResponseEntity<CertificationDto> addCertification(@Valid @RequestBody CertificationDto dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.ok(pcService.addCertification(auth.getName(), dto));
    }
}
