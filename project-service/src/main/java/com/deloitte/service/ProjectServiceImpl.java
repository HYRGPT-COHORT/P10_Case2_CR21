package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.IssueDto;
import com.deloitte.entity.Project;
import com.deloitte.exception.IssueServiceException;
import com.deloitte.exception.ProjectNameAlreadyExistsException;
import com.deloitte.exception.ProjectNotFoundException;
import com.deloitte.exception.ProjectsNotFoundForOwnerException;
import com.deloitte.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	ProjectRepository projectRepository;

	@Autowired
	IssueFeign issueFeign;

	@Override
	public Project createProject(Project project) {
		if (project.getProjectName() != null && projectRepository.existsByProjectName(project.getProjectName())) {
			throw new ProjectNameAlreadyExistsException(
					"Project with name " + project.getProjectName() + " already exists");
		}
		return projectRepository.save(project);
	}

	@Override
	public List<Project> retrieveAllProject() {
		return projectRepository.findAll();
	}

	@Override
	public Project getByProjectId(Integer projectId) {
		return projectRepository.findById(projectId)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + projectId));
	}

	@Override
	public Project updateProject(Integer projectId, Project project) {
		Project existingProject = projectRepository.findById(projectId)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + projectId));

		if (project.getProjectName() != null && !existingProject.getProjectName().equals(project.getProjectName())
				&& projectRepository.existsByProjectName(project.getProjectName())) {
			throw new ProjectNameAlreadyExistsException(
					"Project with name " + project.getProjectName() + " already exists");
		}

		existingProject.setProjectName(project.getProjectName());
		existingProject.setProjectOwnerId(project.getProjectOwnerId());
		existingProject.setStartDate(project.getStartDate());
		existingProject.setEndDate(project.getEndDate());

		return projectRepository.save(existingProject);
	}

	@Override
	public void deleteProject(Integer projectId) {
		if (!projectRepository.existsById(projectId)) {
			throw new ProjectNotFoundException("Project not found with id: " + projectId);
		}
		projectRepository.deleteById(projectId);
	}

	@Override
	public List<Project> getProjectByProjectOwnerId(Integer ownerId) {
		List<Project> projects = projectRepository.getProjectByProjectOwnerId(ownerId);
		if (projects == null || projects.isEmpty()) {
			throw new ProjectsNotFoundForOwnerException("No projects found for ownerId: " + ownerId);
		}
		return projects;
	}

	@Override
	public List<IssueDto> getIssueByProjectId(Integer projectId) {
		projectRepository.findById(projectId)
				.orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + projectId));

		try {
			return issueFeign.byProject(projectId);
		} catch (Exception ex) {
			throw new IssueServiceException("ISSUE-SERVICE failed or is unavailable");
		}
	}
}