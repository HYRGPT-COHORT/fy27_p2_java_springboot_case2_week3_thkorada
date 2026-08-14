package com.deloitte.shopease.projectservice.service.impl;

import com.deloitte.shopease.projectservice.dto.ProjectRequest;
import com.deloitte.shopease.projectservice.dto.ProjectResponse;
import com.deloitte.shopease.projectservice.entity.Project;
import com.deloitte.shopease.projectservice.exception.ProjectNotFoundException;
import com.deloitte.shopease.projectservice.repository.ProjectRepository;
import com.deloitte.shopease.projectservice.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    @Override
    public ProjectResponse createProject(ProjectRequest request) {
        Project project = Project.builder()
                .projectName(request.getProjectName())
                .projectOwner(request.getProjectOwner())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .build();
        return mapToResponse(projectRepository.save(project));
    }

    @Override
    public ProjectResponse getProjectById(Integer id) {
        return mapToResponse(findById(id));
    }

    @Override
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll()
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<ProjectResponse> getProjectsByOwner(Integer ownerId) {
        return projectRepository.findByProjectOwner(ownerId)
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public ProjectResponse updateProject(Integer id, ProjectRequest request) {
        Project project = findById(id);
        project.setProjectName(request.getProjectName());
        project.setProjectOwner(request.getProjectOwner());
        project.setStartDate(request.getStartDate());
        project.setEndDate(request.getEndDate());
        return mapToResponse(projectRepository.save(project));
    }

    @Override
    public void deleteProject(Integer id) {
        projectRepository.delete(findById(id));
    }

    private Project findById(Integer id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + id));
    }

    private ProjectResponse mapToResponse(Project project) {
        return ProjectResponse.builder()
                .id(project.getId())
                .projectName(project.getProjectName())
                .projectOwner(project.getProjectOwner())
                .startDate(project.getStartDate())
                .endDate(project.getEndDate())
                .build();
    }
}