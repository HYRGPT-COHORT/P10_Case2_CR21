package com.deloitte.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.Issue;
import com.deloitte.dto.LogInDto;
import com.deloitte.entity.User;
import com.deloitte.service.UserService;

@RestController

@RequestMapping("/api/users")

public class UserController {

	@Autowired
	private UserService userService;
	
	private static final Logger log = LoggerFactory.getLogger(UserController.class);

	@PostMapping("${endpoint.user.signup}")
	public ResponseEntity<String> signup(@RequestBody User user) {
		User createdUser = userService.signUp(user);
		log.info("signing up the user");
		return ResponseEntity.status(HttpStatus.CREATED)
				.body("Your account is created successfully. User ID: " + createdUser.getUserId());
	}

	@PostMapping("${endpoint.user.login}")
	public ResponseEntity<User> logIn(@RequestBody LogInDto logindto) {
		User user = userService.logIn(logindto.getEmail(), logindto.getPassword());
		log.info("logging in the user");
		if (user != null) {
			return ResponseEntity.ok(user);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(user);
		}
	}

	@GetMapping("${endpoint.user.getbyid}")
	ResponseEntity<User> getUserByCustomerId(@PathVariable int id) {
		User user = userService.getById(id);
		log.info("users fetched by user id");
		if (user != null) {
			return ResponseEntity.status(HttpStatus.OK).body(user);
		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}

	}

	@GetMapping("${endpoint.user.getall}")
	public ResponseEntity<List<User>> viewall() {
		List<User> user = userService.viewAll();
		log.info("retieved all the users");
		if (user != null) {
			return ResponseEntity.status(HttpStatus.OK).body(user);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(user);
		}
	}

	@GetMapping("${endpoint.user.getissuesbyuserid}")
	public ResponseEntity<List<Issue>> getIssueByUserId(@PathVariable Integer userId) {
		List<Issue> issue = userService.getIssueById(userId);
		log.info("fetched issues by user id");
		if (issue != null) {
			return ResponseEntity.status(HttpStatus.OK).body(issue);
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(issue);
	}

}
