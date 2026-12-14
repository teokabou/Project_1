package com.example.demo.controller;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.dto.CreateTaskRequest;
import com.example.demo.dto.TaskResponse;
import com.example.demo.dto.UpdateTaskStatusRequest;
import com.example.demo.service.TaskService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class TaskController {
    private final TaskService taskService;
    
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/projects/{projectId}/tasks")
    public ResponseEntity<List<TaskResponse>> getAllTasksByProjectId(@PathVariable Integer projectId) {
        List<TaskResponse> tasks = taskService.getAllTasks(projectId);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/tasks/{taskId}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Integer taskId) {
        TaskResponse task = taskService.getTaskById( taskId);
        return ResponseEntity.ok(task);
    }

    @PostMapping("/projects/{projectId}/tasks")
    public ResponseEntity<TaskResponse> createTask(@Valid @PathVariable Integer projectId,@Valid @RequestBody CreateTaskRequest request) {
        TaskResponse createdTask = taskService.createTask(request, projectId);
        return ResponseEntity.status(201).body(createdTask);
    }

    @PatchMapping("/tasks/{taskId}/status")
    public ResponseEntity<TaskResponse> updateTaskStatus(@PathVariable Integer taskId,@Valid @RequestBody UpdateTaskStatusRequest request) {
        TaskResponse updatedTask = taskService.updateTaskStatus(taskId, request.status());
        return ResponseEntity.ok(updatedTask);
    }
    
    @DeleteMapping("/tasks/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Integer taskId) {
        taskService.deleteTask(taskId);
        return ResponseEntity.noContent().build();
    }
}
