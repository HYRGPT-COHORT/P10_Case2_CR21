package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.IssueDto;
import com.deloitte.entity.Project;

public interface ProjectService {

	Project createProject(Project project);

	List<Project> retrieveAllProject();
	
	Project getByProjectId(Integer projectId);
	
	void deleteProject(Integer projectId);

	Project updateProject(Integer projectId, Project project);
	
	List<Project> getProjectByProjectOwnerId(Integer ownerId);
	
	List<IssueDto> getIssueByProjectId(Integer projectId);

}
