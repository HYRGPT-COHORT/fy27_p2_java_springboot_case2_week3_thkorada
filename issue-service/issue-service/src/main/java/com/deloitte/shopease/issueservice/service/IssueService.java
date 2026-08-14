package com.deloitte.shopease.issueservice.service;

import com.deloitte.shopease.issueservice.dto.IssueRequest;
import com.deloitte.shopease.issueservice.dto.IssueResponse;
import java.util.List;

public interface IssueService {
    IssueResponse createIssue(IssueRequest request);
    IssueResponse getIssueById(Integer id);
    List<IssueResponse> getAllIssues();
    List<IssueResponse> getIssuesByProject(Integer projectId);
    List<IssueResponse> getIssuesByStatus(String status);
    List<IssueResponse> getIssuesByPriority(String priority);
    List<IssueResponse> getIssuesByType(String type);
    List<IssueResponse> getIssuesByAssignee(Integer assignee);
    List<IssueResponse> getIssuesByCreatedBy(Integer createdBy);
    List<IssueResponse> getIssuesBySprint(String sprint);
    IssueResponse updateIssue(Integer id, IssueRequest request);
    void deleteIssue(Integer id);
}