package backend.service;



	import backend.entity.Employment;
	import org.springframework.data.domain.Page;
	import org.springframework.data.domain.Pageable;

	public interface EmploymentService {

	    Employment create(Employment employment);

	    Page<Employment> getAll(Pageable pageable);

	    Employment getById(Long id);

	    Employment update(Long id, Employment employment);

	    void delete(Long id);
	}


