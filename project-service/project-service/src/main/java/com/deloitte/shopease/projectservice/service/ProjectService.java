package com.deloitte.shopease.projectservice.service;

import com.deloitte.shopease.projectservice.dto.ProjectRequest;
import com.deloitte.shopease.projectservice.dto.ProjectResponse;
import java.util.List;

public interface ProjectService {
    ProjectResponse createProject(ProjectRequest request);
    ProjectResponse getProjectById(Integer id);
    List<ProjectResponse> getAllProjects();
    List<ProjectResponse> getProjectsByOwner(Integer ownerId);
    ProjectResponse updateProject(Integer id, ProjectRequest request);
    void deleteProject(Integer id);
}