package com.deloitte.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.entity.Issue;
import com.deloitte.exception.InvalidIssueRequestException;
import com.deloitte.exception.IssueNotFoundException;
import com.deloitte.exception.IssuesNotFoundException;
import com.deloitte.repository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService {

	@Autowired
	IssueRepository issueRepository;

	@Override
	public Issue createIssue(Issue issue) {
		if (issue == null) {
			throw new InvalidIssueRequestException("Issue body is required");
		}
		Date now = new Date();
		if (issue.getCreatedOn() == null)
			issue.setCreatedOn(now);
		issue.setLastUpdatedOn(now);
		return issueRepository.save(issue);
	}

	@Override
	public List<Issue> retrieveAll() {
		return issueRepository.findAll(); 
	}

	@Override
	public Issue getById(Integer issueId) {
		if (issueId == null) {
			throw new InvalidIssueRequestException("issueId is required");
		}
		return issueRepository.findById(issueId)
				.orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + issueId));
	}

	@Override
	public Issue updateIssue(Integer issueId, Issue updated) {
		if (issueId == null) {
			throw new InvalidIssueRequestException("issueId is required");
		}
		if (updated == null) {
			throw new InvalidIssueRequestException("Issue body is required");
		}

		Issue existing = issueRepository.findById(issueId)
				.orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + issueId));

		existing.setAssigneeId(updated.getAssigneeId());
		existing.setCreatedBy(updated.getCreatedBy());
		existing.setDescription(updated.getDescription());
		existing.setPriority(updated.getPriority());
		existing.setProjectId(updated.getProjectId());
		existing.setSprint(updated.getSprint());
		existing.setIssuestatus(updated.getIssuestatus());
		existing.setIssueType(updated.getIssueType());
		existing.setSummary(updated.getSummary());
		existing.setStoryPoint(updated.getStoryPoint());
		existing.setTags(updated.getTags());
		existing.setLastUpdatedOn(new Date());

		return issueRepository.save(existing);
	}

	@Override
	public List<Issue> getIssuesByProjectId(Integer projectId) {
		if (projectId == null) {
			throw new InvalidIssueRequestException("projectId is required");
		}
		List<Issue> issues = issueRepository.findByProjectId(projectId);
		if (issues == null || issues.isEmpty()) {
			throw new IssuesNotFoundException("No issues found for projectId: " + projectId);
		}
		return issues;
	}

	@Override
	public List<Issue> getIssuesByOwnerId(Integer ownerId) {
		if (ownerId == null) {
			throw new InvalidIssueRequestException("ownerId is required");
		}
		List<Issue> issues = issueRepository.findByCreatedBy(ownerId);
		if (issues == null || issues.isEmpty()) {
			throw new IssuesNotFoundException("No issues found for ownerId: " + ownerId);
		}
		return issues;
	}

	@Override
	public List<Issue> getIssuesByAssigneeId(Integer assigneeId) {
		if (assigneeId == null) {
			throw new InvalidIssueRequestException("assigneeId is required");
		}
		List<Issue> issues = issueRepository.findByAssigneeId(assigneeId);
		if (issues == null || issues.isEmpty()) {
			throw new IssuesNotFoundException("No issues found for assigneeId: " + assigneeId);
		}
		return issues;
	}
}