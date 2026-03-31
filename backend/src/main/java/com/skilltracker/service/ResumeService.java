package com.skilltracker.service;

import com.skilltracker.dto.CertificationDto;
import com.skilltracker.dto.ProjectDto;
import com.skilltracker.dto.ResumeDto;
import com.skilltracker.dto.StudentSkillDto;
import com.skilltracker.exception.ResourceNotFoundException;
import com.skilltracker.model.Resume;
import com.skilltracker.model.User;
import com.skilltracker.repository.CertificationRepository;
import com.skilltracker.repository.ProjectRepository;
import com.skilltracker.repository.ResumeRepository;
import com.skilltracker.repository.StudentSkillRepository;
import com.skilltracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ResumeService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private StudentSkillRepository studentSkillRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private CertificationRepository certificationRepository;

    public ResumeDto generateResumeParameters(String email, String summary, String template) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Optional<Resume> existingResume = resumeRepository.findByUser(user);
        Resume resume;
        if (existingResume.isPresent()) {
            resume = existingResume.get();
            resume.setSummary(summary);
            resume.setTemplate(template);
        } else {
            resume = Resume.builder()
                    .user(user)
                    .summary(summary)
                    .template(template)
                    .build();
        }
        resumeRepository.save(resume);

        List<StudentSkillDto> skills = studentSkillRepository.findByUser(user).stream()
                .map(ss -> StudentSkillDto.builder()
                        .id(ss.getId())
                        .skillId(ss.getSkill().getId())
                        .skillName(ss.getSkill().getName())
                        .proficiencyLevel(ss.getProficiencyLevel())
                        .build()).collect(Collectors.toList());

        List<ProjectDto> projects = projectRepository.findByUser(user).stream()
                .map(p -> ProjectDto.builder()
                        .id(p.getId())
                        .title(p.getTitle())
                        .description(p.getDescription())
                        .techStack(p.getTechStack())
                        .githubLink(p.getGithubLink())
                        .build()).collect(Collectors.toList());

        List<CertificationDto> certifications = certificationRepository.findByUser(user).stream()
                .map(c -> CertificationDto.builder()
                        .id(c.getId())
                        .name(c.getName())
                        .issuer(c.getIssuer())
                        .issueDate(c.getIssueDate())
                        .build()).collect(Collectors.toList());

        return ResumeDto.builder()
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .college(user.getCollege())
                .branch(user.getBranch())
                .graduationYear(user.getGraduationYear())
                .summary(resume.getSummary())
                .skills(skills)
                .projects(projects)
                .certifications(certifications)
                .build();
    }

    public ResumeDto getResume(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Resume resume = resumeRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Resume not generated yet"));

        List<StudentSkillDto> skills = studentSkillRepository.findByUser(user).stream()
                .map(ss -> StudentSkillDto.builder()
                        .id(ss.getId())
                        .skillId(ss.getSkill().getId())
                        .skillName(ss.getSkill().getName())
                        .proficiencyLevel(ss.getProficiencyLevel())
                        .build()).collect(Collectors.toList());

        List<ProjectDto> projects = projectRepository.findByUser(user).stream()
                .map(p -> ProjectDto.builder()
                        .id(p.getId())
                        .title(p.getTitle())
                        .description(p.getDescription())
                        .techStack(p.getTechStack())
                        .githubLink(p.getGithubLink())
                        .build()).collect(Collectors.toList());

        List<CertificationDto> certifications = certificationRepository.findByUser(user).stream()
                .map(c -> CertificationDto.builder()
                        .id(c.getId())
                        .name(c.getName())
                        .issuer(c.getIssuer())
                        .issueDate(c.getIssueDate())
                        .build()).collect(Collectors.toList());

        return ResumeDto.builder()
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .college(user.getCollege())
                .branch(user.getBranch())
                .graduationYear(user.getGraduationYear())
                .summary(resume.getSummary())
                .skills(skills)
                .projects(projects)
                .certifications(certifications)
                .build();
    }
}
