package com.example.To.Do.List.exception;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


public class TaskNotFoundException extends RuntimeException{

	public TaskNotFoundException(String msg) {
		super(msg);
	}



}
