package com.deloitte.shopease.issueservice.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "issue")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer assignee;

    @Column(name = "created_on")
    private LocalDate createdOn;

    @Column(name = "last_updated")
    private LocalDate lastUpdated;

    private Integer project;

    private String description;

    private String summary;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "created_by")
    private Integer createdBy;

    private String sprint;

    @Column(name = "story_point")
    private Integer storyPoint;

    private String tags;

    @Enumerated(EnumType.STRING)
    private Type type;

    @PrePersist
    public void onCreate() {
        this.createdOn = LocalDate.now();
        this.lastUpdated = LocalDate.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.lastUpdated = LocalDate.now();
    }
}