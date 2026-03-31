package com.skilltracker.controller;

import com.skilltracker.dto.SkillDto;
import com.skilltracker.dto.StudentSkillDto;
import com.skilltracker.service.SkillService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SkillController {

    @Autowired
    private SkillService skillService;

    @GetMapping("/skills")
    public ResponseEntity<List<SkillDto>> getAllSkills() {
        return ResponseEntity.ok(skillService.getAllSkills());
    }

    // Role ADMIN required to create new skills globally
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/skills")
    public ResponseEntity<SkillDto> addSkill(@Valid @RequestBody SkillDto skillDto) {
        return ResponseEntity.ok(skillService.addSkill(skillDto));
    }

    @PostMapping("/student-skills")
    public ResponseEntity<StudentSkillDto> assignSkillToStudent(@Valid @RequestBody StudentSkillDto studentSkillDto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        return ResponseEntity.ok(skillService.addOrUpdateStudentSkill(email, studentSkillDto));
    }
}
