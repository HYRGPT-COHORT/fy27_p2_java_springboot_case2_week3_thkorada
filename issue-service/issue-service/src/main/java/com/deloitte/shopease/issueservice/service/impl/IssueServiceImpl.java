package com.deloitte.shopease.issueservice.service.impl;

import com.deloitte.shopease.issueservice.dto.IssueRequest;
import com.deloitte.shopease.issueservice.dto.IssueResponse;
import com.deloitte.shopease.issueservice.entity.Issue;
import com.deloitte.shopease.issueservice.entity.Priority;
import com.deloitte.shopease.issueservice.entity.Status;
import com.deloitte.shopease.issueservice.entity.Type;
import com.deloitte.shopease.issueservice.exception.IssueNotFoundException;
import com.deloitte.shopease.issueservice.repository.IssueRepository;
import com.deloitte.shopease.issueservice.service.IssueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IssueServiceImpl implements IssueService {

    private final IssueRepository issueRepository;

    @Override
    public IssueResponse createIssue(IssueRequest request) {
        Issue issue = Issue.builder()
                .summary(request.getSummary())
                .description(request.getDescription())
                .priority(request.getPriority())
                .status(request.getStatus())
                .type(request.getType())
                .project(request.getProject())
                .assignee(request.getAssignee())
                .createdBy(request.getCreatedBy())
                .sprint(request.getSprint())
                .storyPoint(request.getStoryPoint())
                .tags(request.getTags())
                .build();
        return mapToResponse(issueRepository.save(issue));
    }

    @Override
    public IssueResponse getIssueById(Integer id) {
        return mapToResponse(findById(id));
    }

    @Override
    public List<IssueResponse> getAllIssues() {
        return issueRepository.findAll()
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<IssueResponse> getIssuesByProject(Integer projectId) {
        return issueRepository.findByProject(projectId)
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<IssueResponse> getIssuesByStatus(String status) {
        return issueRepository.findByStatus(Status.valueOf(status.toUpperCase()))
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<IssueResponse> getIssuesByPriority(String priority) {
        return issueRepository.findByPriority(Priority.valueOf(priority.toUpperCase()))
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<IssueResponse> getIssuesByType(String type) {
        return issueRepository.findByType(Type.valueOf(type.toUpperCase()))
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<IssueResponse> getIssuesByAssignee(Integer assignee) {
        return issueRepository.findByAssignee(assignee)
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<IssueResponse> getIssuesByCreatedBy(Integer createdBy) {
        return issueRepository.findByCreatedBy(createdBy)
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<IssueResponse> getIssuesBySprint(String sprint) {
        return issueRepository.findBySprint(sprint)
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public IssueResponse updateIssue(Integer id, IssueRequest request) {
        Issue issue = findById(id);
        issue.setSummary(request.getSummary());
        issue.setDescription(request.getDescription());
        issue.setPriority(request.getPriority());
        issue.setStatus(request.getStatus());
        issue.setType(request.getType());
        issue.setProject(request.getProject());
        issue.setAssignee(request.getAssignee());
        issue.setCreatedBy(request.getCreatedBy());
        issue.setSprint(request.getSprint());
        issue.setStoryPoint(request.getStoryPoint());
        issue.setTags(request.getTags());
        return mapToResponse(issueRepository.save(issue));
    }

    @Override
    public void deleteIssue(Integer id) {
        issueRepository.delete(findById(id));
    }

    private Issue findById(Integer id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + id));
    }

    private IssueResponse mapToResponse(Issue issue) {
        return IssueResponse.builder()
                .id(issue.getId())
                .summary(issue.getSummary())
                .description(issue.getDescription())
                .priority(issue.getPriority())
                .status(issue.getStatus())
                .type(issue.getType())
                .project(issue.getProject())
                .assignee(issue.getAssignee())
                .createdBy(issue.getCreatedBy())
                .sprint(issue.getSprint())
                .storyPoint(issue.getStoryPoint())
                .tags(issue.getTags())
                .createdOn(issue.getCreatedOn())
                .lastUpdated(issue.getLastUpdated())
                .build();
    }
}