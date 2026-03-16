package com.deloitte.entity;

import java.util.Date;

import com.deloitte.enums.IssueType;
import com.deloitte.enums.Priority;
import com.deloitte.enums.Status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;

@Entity
@Table(name = "tbl_issue")
public class Issue {

	@Id
	@TableGenerator(name = "issue_gen", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE, generator = "issue_gen")
	private Integer issueId;

	@Column(name = "assignee_id", nullable = false)
	private Integer assigneeId;
	
	@Column(name = "created_by", nullable = false)
	private Integer createdBy;

	@Column(name = "created_on", nullable = false)
	private Date createdOn;

	@Column(name = "description", nullable = false)
	private String description;

	@Column(name = "last_updated_on", nullable = false)
	private Date lastUpdatedOn;

	@Enumerated(EnumType.STRING)
	@Column(name = "priority")
	private Priority priority;
	
	@Column(name = "project_id", nullable = false)
	private Integer projectId;
	
	@Column(name = "sprint")
	private String sprint;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "issue_status", nullable = false)
	private Status issuestatus;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "issue_type", nullable = false)
	private IssueType issueType;
	
	@Column(name = "summary")
	private String summary;

	public Integer getIssueId() {
		return issueId;
	}

	public void setIssueId(Integer issueId) {
		this.issueId = issueId;
	}

	public Integer getAssigneeId() {
		return assigneeId;
	}

	public void setAssigneeId(Integer assigneeId) {
		this.assigneeId = assigneeId;
	}

	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}

	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}

	public Priority getPriority() {
		return priority;
	}

	public void setPriority(Priority priority) {
		this.priority = priority;
	}

	public Integer getProjectId() {
		return projectId;
	}

	public void setProjectId(Integer projectId) {
		this.projectId = projectId;
	}

	public String getSprint() {
		return sprint;
	}

	public void setSprint(String sprint) {
		this.sprint = sprint;
	}

	public Status getIssuestatus() {
		return issuestatus;
	}

	public void setIssuestatus(Status issuestatus) {
		this.issuestatus = issuestatus;
	}

	public IssueType getIssueType() {
		return issueType;
	}

	public void setIssueType(IssueType issueType) {
		this.issueType = issueType;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public Integer getStoryPoint() {
		return storyPoint;
	}

	public void setStoryPoint(Integer storyPoint) {
		this.storyPoint = storyPoint;
	}

	public String getTags() {
		return tags;
	}

	public void setTags(String tags) {
		this.tags = tags;
	}

	@Column(name = "story_point")
	private Integer storyPoint;	
	
	@Column(name = "tags")
	private String tags;
	
	
}
