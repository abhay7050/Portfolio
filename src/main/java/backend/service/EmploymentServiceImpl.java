package backend.service;

import backend.entity.Employment;
import backend.repository.EmploymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmploymentServiceImpl implements EmploymentService {

    private final EmploymentRepository repository;
    
    

    public EmploymentServiceImpl(EmploymentRepository repository) {
		super();
		this.repository = repository;
	}

	@Override
    public Employment create(Employment employment) {
        return repository.save(employment);
    }

    @Override
    public Page<Employment> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public Employment getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employment not found"));
    }

    @Override
    public Employment update(Long id, Employment employment) {

        Employment existing = getById(id);
        existing.setCompany(employment.getCompany());
        existing.setRole(employment.getRole());
        existing.setDuration(employment.getDuration());

        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
