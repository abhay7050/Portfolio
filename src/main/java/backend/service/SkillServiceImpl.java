package backend.service;



import backend.entity.Skill;
import backend.repository.SkillRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class SkillServiceImpl implements SkillService {

    private final SkillRepository repository;
    
    

    public SkillServiceImpl(SkillRepository repository) {
		super();
		this.repository = repository;
	}

	@Override
    public Skill createSkill(Skill skill) {
        return repository.save(skill);
    }

	public Page<Skill> getAll(Pageable pageable) {
	    return repository.findAll(pageable);
	}


    @Override
    public Skill getSkillById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill not found"));
    }

    @Override
    public Skill updateSkill(Long id, Skill skill) {

        Skill existing = getSkillById(id);
        existing.setName(skill.getName());
        existing.setProficiency(skill.getProficiency());

        return repository.save(existing);
    }

    @Override
    public void deleteSkill(Long id) {
        repository.deleteById(id);
    }

	
}
