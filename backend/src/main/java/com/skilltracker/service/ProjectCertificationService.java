package com.skilltracker.service;

import com.skilltracker.dto.CertificationDto;
import com.skilltracker.dto.ProjectDto;
import com.skilltracker.exception.ResourceNotFoundException;
import com.skilltracker.model.Certification;
import com.skilltracker.model.Project;
import com.skilltracker.model.User;
import com.skilltracker.repository.CertificationRepository;
import com.skilltracker.repository.ProjectRepository;
import com.skilltracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectCertificationService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private CertificationRepository certificationRepository;

    @Autowired
    private UserRepository userRepository;

    public List<ProjectDto> getProjects(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return projectRepository.findByUser(user).stream().map(p -> ProjectDto.builder()
                .id(p.getId())
                .title(p.getTitle())
                .description(p.getDescription())
                .techStack(p.getTechStack())
                .githubLink(p.getGithubLink())
                .build()).collect(Collectors.toList());
    }

    public ProjectDto addProject(String email, ProjectDto dto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Project project = Project.builder()
                .user(user)
                .title(dto.getTitle())
                .description(dto.getDescription())
                .techStack(dto.getTechStack())
                .githubLink(dto.getGithubLink())
                .build();

        project = projectRepository.save(project);
        dto.setId(project.getId());
        return dto;
    }

    public List<CertificationDto> getCertifications(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return certificationRepository.findByUser(user).stream().map(c -> CertificationDto.builder()
                .id(c.getId())
                .name(c.getName())
                .issuer(c.getIssuer())
                .issueDate(c.getIssueDate())
                .build()).collect(Collectors.toList());
    }

    public CertificationDto addCertification(String email, CertificationDto dto) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Certification cert = Certification.builder()
                .user(user)
                .name(dto.getName())
                .issuer(dto.getIssuer())
                .issueDate(dto.getIssueDate())
                .build();

        cert = certificationRepository.save(cert);
        dto.setId(cert.getId());
        return dto;
    }
}
