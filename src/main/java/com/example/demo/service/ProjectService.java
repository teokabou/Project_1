package com.example.demo.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.repository.ProjectRepository;
import com.example.demo.entity.Project;
import com.example.demo.dto.CreateProjectRequest;
import com.example.demo.dto.ProjectResponse;
import java.util.List;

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

}