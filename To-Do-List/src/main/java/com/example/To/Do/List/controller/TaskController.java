package com.example.To.Do.List.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.To.Do.List.models.Task;
import com.example.To.Do.List.service.TaskService;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

	 @Autowired
	    private TaskService taskService;

	 @GetMapping
	    public ResponseEntity<List<Task>> getAllTasks() {
	        return ResponseEntity.ok(taskService.getAllTask());
	    }

	 @GetMapping("/{id}")
	 public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
	     return ResponseEntity.ok(taskService.findTaskById(id));
	 }

	    @GetMapping("/completed")
	    public ResponseEntity<List<Task>> getAllCompletedTasks() {
	        return ResponseEntity.ok(taskService.findAllCompletedTask());
	    }

	    @GetMapping("/incomplete")
	    public ResponseEntity<List<Task>> getAllIncompleteTasks() {
	        return ResponseEntity.ok(taskService.findAllInCompleteTask());
	    }

	    @PostMapping
	    public ResponseEntity<Task> createTask(@RequestBody Task task) {
	        return ResponseEntity.ok(taskService.createNewTask(task));
	    }
	    @PutMapping("/{id}")
	    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task task) {
	        return ResponseEntity.ok(taskService.updateTask(id, task));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Boolean> deleteTask(@PathVariable Long id) {
	        taskService.deleteTask(id);
	        return ResponseEntity.ok(true);
	    }
}
