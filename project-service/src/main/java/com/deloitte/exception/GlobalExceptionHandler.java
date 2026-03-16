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

    @ExceptionHandler(ProjectNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProjectNotFound(ProjectNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body(ex.getMessage()));
    }

    @ExceptionHandler(ProjectsNotFoundForOwnerException.class)
    public ResponseEntity<ErrorResponse> handleOwnerNotFound(ProjectsNotFoundForOwnerException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body(ex.getMessage()));
    }

    @ExceptionHandler(ProjectNameAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleNameConflict(ProjectNameAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body(ex.getMessage()));
    }

    @ExceptionHandler(ProjectIdMismatchException.class)
    public ResponseEntity<ErrorResponse> handleIdMismatch(ProjectIdMismatchException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body(ex.getMessage()));
    }

    @ExceptionHandler(IssueServiceException.class)
    public ResponseEntity<ErrorResponse> handleIssueService(IssueServiceException ex) {
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(body(ex.getMessage()));
    }

    @ExceptionHandler(GlobalException.class)
    public ResponseEntity<ErrorResponse> handleGlobal(GlobalException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body(ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleAny(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body("Unexpected error"));
    }
}