package com.deloitte.shopease.projectservice.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder
public class ProjectResponse {
    private Integer id;
    private String projectName;
    private Integer projectOwner;
    private LocalDate startDate;
    private LocalDate endDate;
}