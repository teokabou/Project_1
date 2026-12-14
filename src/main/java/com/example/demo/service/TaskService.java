package com.example.demo.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.dto.CreateTaskRequest;
import com.example.demo.dto.TaskResponse;
import com.example.demo.entity.Project;
import com.example.demo.entity.Task;
import com.example.demo.entity.Task.TaskStatus;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ProjectRepository;
import com.example.demo.repository.TaskRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;

    public TaskService(TaskRepository taskRepository, ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
    }

    @Transactional
    public TaskResponse createTask(CreateTaskRequest request, Integer projectId) {
        Project validatedProject = projectRepository.findById(projectId)
            .orElseThrow(() -> new ResourceNotFoundException
                ("Project not found with id: " + projectId));
        Task task = new Task(request.name(), validatedProject, request.description());
        return toResponse(taskRepository.save(task));
    }

    @Transactional
    public void deleteTask(Integer taskId) {
        Task task=taskRepository.findById(taskId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Task not found with id: " + taskId
            ));
        taskRepository.delete(task);
    }

    @Transactional
    public TaskResponse updateTaskStatus(Integer taskId, TaskStatus status) {
        Task task = taskRepository.findById(taskId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Task not found with id: " + taskId
            ));
        task.setStatus(status);
        Task updatedTask = taskRepository.save(task);
        return toResponse(updatedTask);
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks(Integer projectId) {
        projectRepository.findById(projectId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Project not found with id: " + projectId
            ));
        return taskRepository.findAllByProjectId(projectId)
            .stream()
            .map(this::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Integer taskId) {
        Task task = taskRepository.findById(taskId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Task not found with id: " + taskId
            ));
        return toResponse(task);
    }

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
            task.getId(),
            task.getName(),
            task.getDescription(),
            task.getProject().getId(),
            task.getStatus(),
            task.getCreatedAt(),
            task.getUpdatedAt()
        );
    }
}
