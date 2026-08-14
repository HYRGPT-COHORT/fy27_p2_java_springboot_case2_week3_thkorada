package com.deloitte.shopease.issueservice.dto;

import com.deloitte.shopease.issueservice.entity.Priority;
import com.deloitte.shopease.issueservice.entity.Status;
import com.deloitte.shopease.issueservice.entity.Type;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class IssueRequest {

    @NotBlank(message = "Summary is required")
    private String summary;

    private String description;

    @NotNull(message = "Priority is required")
    private Priority priority;

    @NotNull(message = "Status is required")
    private Status status;

    @NotNull(message = "Type is required")
    private Type type;

    @NotNull(message = "Project is required")
    private Integer project;

    private Integer assignee;
    private Integer createdBy;
    private String sprint;
    private Integer storyPoint;
    private String tags;
}