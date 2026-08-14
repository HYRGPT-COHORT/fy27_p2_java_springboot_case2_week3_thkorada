package com.deloitte.shopease.issueservice.repository;

import com.deloitte.shopease.issueservice.entity.Issue;
import com.deloitte.shopease.issueservice.entity.Priority;
import com.deloitte.shopease.issueservice.entity.Status;
import com.deloitte.shopease.issueservice.entity.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Integer> {
    List<Issue> findByProject(Integer project);
    List<Issue> findByStatus(Status status);
    List<Issue> findByPriority(Priority priority);
    List<Issue> findByType(Type type);
    List<Issue> findByAssignee(Integer assignee);
    List<Issue> findByCreatedBy(Integer createdBy);
    List<Issue> findBySprint(String sprint);
}