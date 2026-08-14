package com.deloitte.shopease.projectservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ProjectRequest {

    @NotBlank(message = "Project name is required")
    private String projectName;

    @NotNull(message = "Project owner is required")
    private Integer projectOwner;

    private LocalDate startDate;
    private LocalDate endDate;
}