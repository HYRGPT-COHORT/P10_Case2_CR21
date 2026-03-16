package com.deloitte.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.dto.Issue;


@FeignClient(name = "ISSUE-SERVICE", path = "/api/issues")
public interface IssueFeign {
	
	@GetMapping("/owner/{ownerId}")
    List<Issue> byOwner(@PathVariable("ownerId") Integer ownerId);
}
