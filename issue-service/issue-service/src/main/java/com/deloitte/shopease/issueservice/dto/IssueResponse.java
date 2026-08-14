package com.deloitte.shopease.issueservice.dto;

import com.deloitte.shopease.issueservice.entity.Priority;
import com.deloitte.shopease.issueservice.entity.Status;
import com.deloitte.shopease.issueservice.entity.Type;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder
public class IssueResponse {
    private Integer id;
    private String summary;
    private String description;
    private Priority priority;
    private Status status;
    private Type type;
    private Integer project;
    private Integer assignee;
    private Integer createdBy;
    private String sprint;
    private Integer storyPoint;
    private String tags;
    private LocalDate createdOn;
    private LocalDate lastUpdated;
}