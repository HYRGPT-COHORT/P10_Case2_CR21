package com.deloitte.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.IssueDto;
import com.deloitte.entity.Project;
import com.deloitte.exception.ProjectIdMismatchException;
import com.deloitte.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

	@Autowired
	private ProjectService projectservice;
	
	private static final Logger log = LoggerFactory.getLogger(ProjectController.class);

	@PostMapping("${endpoint.project.createProject}")
	public ResponseEntity<Project> createProject(@RequestBody Project project) {
		Project createdProject = projectservice.createProject(project);
		log.info("project created");
		return ResponseEntity.status(HttpStatus.CREATED).body(createdProject);
	}

	@GetMapping("${endpoint.project.retrieveAll}")
	public ResponseEntity<List<Project>> retrieveAllProject() {
		log.info("retrieved all the projects");
		return ResponseEntity.ok(projectservice.retrieveAllProject());
	}

	@GetMapping("${endpoint.project.getProjectById}")
	public ResponseEntity<Project> getProjectById(@PathVariable Integer projectId) {
		log.info("project fetched by the id");
		return ResponseEntity.ok(projectservice.getByProjectId(projectId));
	}

	@PutMapping("${endpoint.project.update}")
	public ResponseEntity<Project> updateProject(@PathVariable Integer projectId, @RequestBody Project project) {
		if (project.getProjectId() != null && !projectId.equals(project.getProjectId())) {
			throw new ProjectIdMismatchException("Path projectId does not match body projectId");
		}
		log.info("project update");
		return ResponseEntity.ok(projectservice.updateProject(projectId, project));
	}

	@DeleteMapping("${endpoint.project.delete}")
	public ResponseEntity<String> deleteProject(@PathVariable Integer projectId) {
		projectservice.deleteProject(projectId);
		log.info("project deleted");
		return ResponseEntity.ok("Project deleted successfully");
	}

	@GetMapping("${endpoint.project.getProjectByOwnerId}")
	public ResponseEntity<List<Project>> getProjectByOwnerId(@PathVariable Integer ownerId) {
		log.info("project fetched by owner id");
		return ResponseEntity.ok(projectservice.getProjectByProjectOwnerId(ownerId));
	}

	@GetMapping("${endpoint.project.getProjectByProjectId}")
	public ResponseEntity<List<IssueDto>> getIssueByProjectId(@PathVariable Integer projectId) {
		log.info("issues fetched by project id");
		return ResponseEntity.ok(projectservice.getIssueByProjectId(projectId));
	}
}