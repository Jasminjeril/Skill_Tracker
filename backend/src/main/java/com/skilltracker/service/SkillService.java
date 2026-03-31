package com.skilltracker.service;

import com.skilltracker.dto.SkillDto;
import com.skilltracker.dto.StudentSkillDto;
import com.skilltracker.exception.BadRequestException;
import com.skilltracker.exception.ResourceNotFoundException;
import com.skilltracker.model.Skill;
import com.skilltracker.model.StudentSkill;
import com.skilltracker.model.User;
import com.skilltracker.repository.SkillRepository;
import com.skilltracker.repository.StudentSkillRepository;
import com.skilltracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SkillService {

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private StudentSkillRepository studentSkillRepository;

    @Autowired
    private UserRepository userRepository;

    public List<SkillDto> getAllSkills() {
        return skillRepository.findAll().stream().map(s -> SkillDto.builder()
                .id(s.getId())
                .name(s.getName())
                .category(s.getCategory())
                .build()).collect(Collectors.toList());
    }

    public SkillDto addSkill(SkillDto skillDto) {
        if (skillRepository.existsByName(skillDto.getName())) {
            throw new BadRequestException("Skill already exists!");
        }

        Skill skill = Skill.builder()
                .name(skillDto.getName())
                .category(skillDto.getCategory())
                .build();

        skill = skillRepository.save(skill);
        skillDto.setId(skill.getId());
        return skillDto;
    }

    public StudentSkillDto addOrUpdateStudentSkill(String email, StudentSkillDto dto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Skill skill = skillRepository.findById(dto.getSkillId())
                .orElseThrow(() -> new ResourceNotFoundException("Skill not found"));

        Optional<StudentSkill> existing = studentSkillRepository.findByUserAndSkill(user, skill);
        StudentSkill studentSkill;

        if (existing.isPresent()) {
            studentSkill = existing.get();
            studentSkill.setProficiencyLevel(dto.getProficiencyLevel());
        } else {
            studentSkill = StudentSkill.builder()
                    .user(user)
                    .skill(skill)
                    .proficiencyLevel(dto.getProficiencyLevel())
                    .build();
        }

        studentSkill = studentSkillRepository.save(studentSkill);
        dto.setId(studentSkill.getId());
        dto.setSkillName(skill.getName());
        return dto;
    }
}
