package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.Issue;
import com.deloitte.entity.User;

public interface UserService {

	User signUp(User user);
	
	User logIn(String email, String password);
	
	User getById(int id);
	
	List<User> viewAll(); 
	
	List<Issue> getIssueById(Integer userId);
}
