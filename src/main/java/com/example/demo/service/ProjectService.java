package com.example.demo.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.repository.ProjectRepository;
import com.example.demo.entity.Project;
import com.example.demo.dto.CreateProjectRequest;
import com.example.demo.dto.ProjectResponse;
import java.util.List;
import com.example.demo.exception.ResourceNotFoundException;

@Service 
public class ProjectService {    
    private final ProjectRepository projectRepository;
    
    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Transactional
    public ProjectResponse createProject(CreateProjectRequest request) {
        Project project = new Project(request.name(), request.description(), Project.ProjectStatus.ACTIVE);
        Project savedProject=projectRepository.save(project);
        return toResponse(savedProject);
    }

    @Transactional(readOnly = true)
    public ProjectResponse findById(Integer id) {
        return projectRepository.findById(id)
            .map(this::toResponse)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Project not found with id: " + id
            )); 
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    private ProjectResponse toResponse(Project project) {
    return new ProjectResponse(
        project.getId(),
        project.getName(),
        project.getDescription(),
        project.getStatus(),
        project.getCreatedAt(),
        project.getUpdatedAt()
    );
    }

    @Transactional
    public ProjectResponse updateProjectStatus(Integer id, Project.ProjectStatus status) {
        Project project = projectRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Project not found with id: " + id
            ));
        project.setStatus(status);
        Project updatedProject = projectRepository.save(project);
        return toResponse(updatedProject);
    }
}