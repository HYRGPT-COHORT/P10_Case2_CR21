package com.deloitte.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.deloitte.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private ErrorResponse body(String msg) {
		ErrorResponse er = new ErrorResponse();
		er.setMessage(msg);
		return er;
	}

	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handleEmailExists(EmailAlreadyExistsException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(body(ex.getMessage()));
	}

	@ExceptionHandler(InvalidCredentialsException.class)
	public ResponseEntity<ErrorResponse> handleInvalidCreds(InvalidCredentialsException ex) {
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body(ex.getMessage()));
	}

	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body(ex.getMessage()));
	}

	@ExceptionHandler(GlobalException.class)
	public ResponseEntity<ErrorResponse> handleGlobal(GlobalException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body(ex.getMessage()));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleAny(Exception ex) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body("Unexpected error"));
	}

	@ExceptionHandler(IssuesNotFoundForUserException.class)
	public ResponseEntity<ErrorResponse> handleIssuesNotFound(IssuesNotFoundForUserException ex) {
		ErrorResponse er = new ErrorResponse();
		er.setMessage(ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(er);
	}

	@ExceptionHandler(IssueServiceException.class)
	public ResponseEntity<ErrorResponse> handleIssueService(IssueServiceException ex) {
		ErrorResponse er = new ErrorResponse();
		er.setMessage(ex.getMessage());
		return ResponseEntity.status(org.springframework.http.HttpStatus.BAD_GATEWAY).body(er);
	}
}