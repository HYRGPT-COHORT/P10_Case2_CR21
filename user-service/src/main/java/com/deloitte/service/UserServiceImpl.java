package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.Issue;
import com.deloitte.entity.User;
import com.deloitte.exception.EmailAlreadyExistsException;
import com.deloitte.exception.GlobalException;
import com.deloitte.exception.InvalidCredentialsException;
import com.deloitte.exception.IssueServiceException;
import com.deloitte.exception.IssuesNotFoundForUserException;
import com.deloitte.exception.UserNotFoundException;
import com.deloitte.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;

	@Autowired
	IssueFeign issueFeign;

	@Override
	public User signUp(User user) {
		User existingUser = userRepository.findByEmail(user.getEmail());
		if (existingUser != null) {
			throw new EmailAlreadyExistsException("Email already exists: " + user.getEmail());
		}
		return userRepository.save(user);
	}

	@Override
	public User logIn(String email, String password) {
		User user = userRepository.findByEmailAndPassword(email, password);
		if (user == null) {
			throw new InvalidCredentialsException("Invalid email or password");
		}
		return user;
	}

	@Override
	public User getById(int id) {
		User user = userRepository.findById(id);
		if (user == null) {
			throw new UserNotFoundException("User not found with id: " + id);
		}
		return user;
	}

	@Override
	public List<Issue> getIssueById(Integer userId) {
	    if (userId == null) {
	        throw new GlobalException("userId is required");
	    }
	    if (!userRepository.existsById(userId)) {
	        throw new UserNotFoundException("User not found with id: " + userId);
	    }

	    try {
	        List<Issue> issues = issueFeign.byOwner(userId);
	        if (issues == null || issues.isEmpty()) {
	            throw new IssuesNotFoundForUserException("No issues found for userId: " + userId);
	        }
	        return issues;
	    } catch (Exception ex) {
	        throw new IssueServiceException("ISSUE-SERVICE failed or is unavailable");
	    }
	}
	
	@Override
	public List<User> viewAll() {
	    List<User> users = userRepository.findAll();
	    if (users == null || users.isEmpty()) {
	        throw new UserNotFoundException("No users found");
	    }
	    return users;
	}

}
