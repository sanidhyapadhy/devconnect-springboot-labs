package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.request.ProjectCreateRequest;
import com.devconnect.DevConnect.dto.request.ProjectPatchRequest;
import com.devconnect.DevConnect.dto.request.ProjectUpdateRequest;
import com.devconnect.DevConnect.dto.response.ProjectResponse;

import java.util.List;

public interface ProjectService {

    public List<ProjectResponse> getAllProjects();

    public ProjectResponse getProjectById(Long projectId);

    public List<ProjectResponse> getProjectBySkill(String skill);

    public List<ProjectResponse> getProjectByDeveloperId(Long developerId);

    public ProjectResponse createProject(ProjectCreateRequest request);

    public ProjectResponse replaceProject(Long projectId, ProjectUpdateRequest request);

    public ProjectResponse updateProject(Long projectId, ProjectPatchRequest request);
}
