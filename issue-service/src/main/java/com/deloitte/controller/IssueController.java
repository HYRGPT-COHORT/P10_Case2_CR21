package com.deloitte.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.deloitte.entity.Issue;
import com.deloitte.service.IssueService;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

	private static final Logger log = LoggerFactory.getLogger(IssueController.class);

	@Autowired
	private IssueService issueService;

	@PostMapping("${endpoint.issue.create}")
	public ResponseEntity<Issue> createIssue(@RequestBody Issue issue) {
		log.info("POST /api/issues called");
		Issue created = issueService.createIssue(issue);
		log.info("POST /api/issues success: issueId={}", created.getIssueId());
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	@GetMapping("${endpoint.issue.getall}")
	public ResponseEntity<List<Issue>> getAll() {
		log.info("GET /api/issues called");
		List<Issue> issues = issueService.retrieveAll();
		log.info("GET /api/issues success: count={}", (issues == null ? 0 : issues.size()));
		return ResponseEntity.ok(issues);
	}

	@GetMapping("${endpoint.issue.getbyid}")
	public ResponseEntity<Issue> getIssueById(@PathVariable Integer issueId) {
		log.info("GET /api/issues/{} called", issueId);
		Issue issue = issueService.getById(issueId);
		if (issue == null) {
			log.warn("GET /api/issues/{} not found", issueId);
			return ResponseEntity.notFound().build();
		}
		log.info("GET /api/issues/{} success", issueId);
		return ResponseEntity.ok(issue);
	}

	@PutMapping("${endpoint.issue.update}")
	public ResponseEntity<Issue> update(@PathVariable Integer issueId, @RequestBody Issue updated) {
		log.info("PUT /api/issues/{} called", issueId);
		Issue saved = issueService.updateIssue(issueId, updated);
		if (saved == null) {
			log.warn("PUT /api/issues/{} not found", issueId);
			return ResponseEntity.notFound().build();
		}
		log.info("PUT /api/issues/{} success", issueId);
		return ResponseEntity.ok(saved);
	}

	@GetMapping("${endpoint.issue.getbyproject}")
	public ResponseEntity<List<Issue>> byProject(@PathVariable Integer projectId) {
		log.info("GET /api/issues/project/{} called", projectId);
		List<Issue> issues = issueService.getIssuesByProjectId(projectId);
		log.info("GET /api/issues/project/{} success: count={}", projectId, (issues == null ? 0 : issues.size()));
		return ResponseEntity.ok(issues);
	}

	@GetMapping("${endpoint.issue.getbyowner}")
	public ResponseEntity<List<Issue>> byOwner(@PathVariable Integer ownerId) {
		log.info("GET /api/issues/owner/{} called", ownerId);
		List<Issue> issues = issueService.getIssuesByOwnerId(ownerId);
		log.info("GET /api/issues/owner/{} success: count={}", ownerId, (issues == null ? 0 : issues.size()));
		return ResponseEntity.ok(issues);
	}

	@GetMapping("${endpoint.issue.getbyassignee}")
	public ResponseEntity<List<Issue>> byAssignee(@PathVariable Integer assigneeId) {
		log.info("GET /api/issues/assignee/{} called", assigneeId);
		List<Issue> issues = issueService.getIssuesByAssigneeId(assigneeId);
		log.info("GET /api/issues/assignee/{} success: count={}", assigneeId, (issues == null ? 0 : issues.size()));
		return ResponseEntity.ok(issues);
	}
}