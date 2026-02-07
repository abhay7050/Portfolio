package backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import backend.entity.Project;
import backend.repository.ProjectRepository;

@Service
public class ProjectService {
	 private final ProjectRepository repository;

	    public ProjectService(ProjectRepository repository) {
	        this.repository = repository;
	    }

	    public Project saveProject(Project project) {
	        return repository.save(project);
	    }

	    public List<Project> getAllProjects() {
	        return repository.findAll();
	    }
}
