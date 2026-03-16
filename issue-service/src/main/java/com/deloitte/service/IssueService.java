package com.deloitte.service;

import java.util.List;

import com.deloitte.entity.Issue;

public interface IssueService {

	Issue createIssue(Issue issue);

	List<Issue> retrieveAll();

	Issue getById(Integer issueId);

	Issue updateIssue(Integer issueId, Issue updated);

	List<Issue> getIssuesByProjectId(Integer projectId);

	List<Issue> getIssuesByOwnerId(Integer ownerId);

	List<Issue> getIssuesByAssigneeId(Integer assigneeId);
}
