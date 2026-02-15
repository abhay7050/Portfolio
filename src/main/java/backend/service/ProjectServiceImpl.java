package backend.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import backend.entity.Project;
import backend.repository.ProjectRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@NoArgsConstructor
@AllArgsConstructor
public class ProjectServiceImpl implements ProjectService{

    private final ProjectRepository repository;
    
    

    public ProjectServiceImpl(ProjectRepository repository) {
		super();
		this.repository = repository;
	}

	@Override
    public Project create(Project project) {
        return repository.save(project);
    }

    @Override
    public Page<Project> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public Project getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }

    @Override
    public Project update(Long id, Project project) {

        Project existing = getById(id);
        existing.setTitle(project.getTitle());
        existing.setDescription(project.getDescription());

        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
