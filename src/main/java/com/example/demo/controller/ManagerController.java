package com.example.demo.controller;

import com.example.demo.dto.TaskDto;
import com.example.demo.model.Task;
import com.example.demo.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manager")
@PreAuthorize("hasAuthority('ROLE_MANAGER')")
public class ManagerController {
	 private final TaskService taskService;

	    public ManagerController(TaskService taskService) { this.taskService = taskService; }

	    @GetMapping("/users/tasks")
	    public ResponseEntity<List<Task>> allTasks() {
	        return ResponseEntity.ok(taskService.findAllTasks());
	    }

	    @PostMapping("/assign-task")
	    public ResponseEntity<Task> assignTask(@Valid @RequestBody TaskDto dto) {
	        Task t = taskService.assignTask(dto.getTitle(), dto.getDescription(), dto.getAssignedToUserId());
	        return ResponseEntity.ok(t);
	    }
}
