package com.deloitte.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deloitte.entity.Issue;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Integer> {

	List<Issue> findByProjectId(Integer projectId);

	List<Issue> findByCreatedBy(Integer createdBy);

	List<Issue> findByAssigneeId(Integer assigneeId);
}
