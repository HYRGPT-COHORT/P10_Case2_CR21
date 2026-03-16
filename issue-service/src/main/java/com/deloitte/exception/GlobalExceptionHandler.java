package com.deloitte.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.deloitte.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private ErrorResponse body(String message) {
		ErrorResponse er = new ErrorResponse();
		er.setMessage(message);
		return er;
	}

	@ExceptionHandler(IssueNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleIssueNotFound(IssueNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body(ex.getMessage()));
	}

	@ExceptionHandler(IssuesNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleIssuesNotFound(IssuesNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body(ex.getMessage()));
	}

	@ExceptionHandler(InvalidIssueRequestException.class)
	public ResponseEntity<ErrorResponse> handleInvalidIssueRequest(InvalidIssueRequestException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body(ex.getMessage()));
	}
}