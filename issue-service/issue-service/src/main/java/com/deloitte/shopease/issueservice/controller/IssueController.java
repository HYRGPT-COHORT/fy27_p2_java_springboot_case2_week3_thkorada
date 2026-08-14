package com.deloitte.shopease.issueservice.controller;

import com.deloitte.shopease.issueservice.dto.IssueRequest;
import com.deloitte.shopease.issueservice.dto.IssueResponse;
import com.deloitte.shopease.issueservice.service.IssueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/issues")
@RequiredArgsConstructor
public class IssueController {

    private final IssueService issueService;

    @PostMapping
    public ResponseEntity<IssueResponse> create(@Valid @RequestBody IssueRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(issueService.createIssue(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<IssueResponse> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(issueService.getIssueById(id));
    }

    @GetMapping
    public ResponseEntity<List<IssueResponse>> getAll() {
        return ResponseEntity.ok(issueService.getAllIssues());
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<IssueResponse>> getByProject(@PathVariable Integer projectId) {
        return ResponseEntity.ok(issueService.getIssuesByProject(projectId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<IssueResponse>> getByStatus(@PathVariable String status) {
        return ResponseEntity.ok(issueService.getIssuesByStatus(status));
    }

    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<IssueResponse>> getByPriority(@PathVariable String priority) {
        return ResponseEntity.ok(issueService.getIssuesByPriority(priority));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<IssueResponse>> getByType(@PathVariable String type) {
        return ResponseEntity.ok(issueService.getIssuesByType(type));
    }

    @GetMapping("/assignee/{assignee}")
    public ResponseEntity<List<IssueResponse>> getByAssignee(@PathVariable Integer assignee) {
        return ResponseEntity.ok(issueService.getIssuesByAssignee(assignee));
    }

    @GetMapping("/created-by/{createdBy}")
    public ResponseEntity<List<IssueResponse>> getByCreatedBy(@PathVariable Integer createdBy) {
        return ResponseEntity.ok(issueService.getIssuesByCreatedBy(createdBy));
    }

    @GetMapping("/sprint/{sprint}")
    public ResponseEntity<List<IssueResponse>> getBySprint(@PathVariable String sprint) {
        return ResponseEntity.ok(issueService.getIssuesBySprint(sprint));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IssueResponse> update(@PathVariable Integer id,
                                                 @Valid @RequestBody IssueRequest request) {
        return ResponseEntity.ok(issueService.updateIssue(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        issueService.deleteIssue(id);
        return ResponseEntity.ok("Issue deleted successfully");
    }
}