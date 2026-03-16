package com.deloitte.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.dto.IssueDto;


@FeignClient(name = "ISSUE-SERVICE", path = "/api/issues")
public interface IssueFeign {
	
	 @GetMapping("/project/{projectId}")
	    public List<IssueDto> byProject(@PathVariable Integer projectId);
}
