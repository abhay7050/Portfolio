package backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import backend.entity.Project;

public interface ProjectService {

	
	 Project create(Project project);

	    Page<Project> getAll(Pageable pageable);

	    Project getById(Long id);

	    Project update(Long id, Project project);

	    void delete(Long id);
}
