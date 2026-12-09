package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.dto.request.ProjectCreateRequest;
import com.devconnect.DevConnect.dto.request.ProjectPatchRequest;
import com.devconnect.DevConnect.dto.request.ProjectUpdateRequest;
import com.devconnect.DevConnect.dto.response.ProjectResponse;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository, DeveloperRepository developerRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
    }

    @Override
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public ProjectResponse getProjectById(Long projectId) {
        return projectRepository.findById(projectId).map(this::toResponse).orElse(null);
    }

    @Override
    public List<ProjectResponse> getProjectBySkill(String skill) {
        return projectRepository.getProjectBySkill(skill).stream().map(this::toResponse).toList();
    }

    @Override
    public List<ProjectResponse> getProjectByDeveloperId(Long developerId) {
        if (!developerRepository.existsById(developerId)) {
            return new ArrayList<>();
        }
        return projectRepository.getProjectsByDeveloperId(developerId).stream().map(this::toResponse).toList();
    }

    @Override
    public ProjectResponse createProject(ProjectCreateRequest request) {
        if (request == null || !validRelationships(request.getProjectOwnerId(), request.getMemberIds()) ||
                projectRepository.existsByProjectTitleIgnoreCase(request.getProjectTitle())) {
            return null;
        }

        Project project = new Project();
        applyCreateFields(project, request);
        return toResponse(projectRepository.save(project));
    }

    @Override
    public ProjectResponse replaceProject(Long projectId, ProjectUpdateRequest request) {
        if (request == null || !projectRepository.existsById(projectId) ||
                !validRelationships(request.getProjectOwnerId(), request.getMemberIds()) ||
                projectRepository.existsByProjectTitleIgnoreCaseAndProjectIdNot(request.getProjectTitle(), projectId)) {
            return null;
        }

        Project project = projectRepository.findById(projectId).orElseThrow();
        project.setProjectTitle(request.getProjectTitle());
        project.setProjectDescription(request.getProjectDescription());
        project.setSkills(request.getSkills());
        project.setProjectOwnerId(request.getProjectOwnerId());
        project.setGitHubUrl(request.getGitHubUrl());
        project.setMemberIds(request.getMemberIds());
        return toResponse(projectRepository.save(project));
    }

    @Override
    public ProjectResponse updateProject(Long projectId, ProjectPatchRequest request) {
        var existing = projectRepository.findById(projectId);
        if (existing.isEmpty() || request == null) {
            return null;
        }

        Project project = existing.get();
        if (request.hasProjectTitle() && request.getProjectTitle() != null &&
                !projectRepository.existsByProjectTitleIgnoreCaseAndProjectIdNot(request.getProjectTitle(), projectId)) {
            project.setProjectTitle(request.getProjectTitle());
        }
        if (request.hasProjectDescription()) project.setProjectDescription(request.getProjectDescription());
        if (request.hasSkills()) project.setSkills(request.getSkills());
        if (request.hasProjectOwnerId() && request.getProjectOwnerId() != null &&
                developerRepository.existsById(request.getProjectOwnerId())) {
            project.setProjectOwnerId(request.getProjectOwnerId());
        }
        if (request.hasGitHubUrl()) project.setGitHubUrl(request.getGitHubUrl());
        if (request.hasMemberIds() && validMemberIds(request.getMemberIds())) {
            project.setMemberIds(request.getMemberIds());
        }
        return toResponse(projectRepository.save(project));
    }

    private void applyCreateFields(Project project, ProjectCreateRequest request) {
        project.setProjectTitle(request.getProjectTitle());
        project.setProjectDescription(request.getProjectDescription());
        project.setSkills(request.getSkills());
        project.setProjectOwnerId(request.getProjectOwnerId());
        project.setGitHubUrl(request.getGitHubUrl());
        project.setMemberIds(request.getMemberIds());
    }

    private boolean validRelationships(Long ownerId, List<Long> memberIds) {
        return ownerId != null && developerRepository.existsById(ownerId) && validMemberIds(memberIds);
    }

    private boolean validMemberIds(List<Long> memberIds) {
        if (memberIds == null) return true;
        return memberIds.stream().allMatch(developerRepository::existsById);
    }

    private ProjectResponse toResponse(Project project) {
        return new ProjectResponse(
                project.getProjectId(),
                project.getProjectTitle(),
                project.getProjectDescription(),
                List.copyOf(project.getSkills()),
                project.getProjectOwnerId(),
                project.getProjectCreatedAt(),
                project.getProjectUpdatedAt(),
                project.getGitHubUrl(),
                List.copyOf(project.getMemberIds())
        );
    }
}
