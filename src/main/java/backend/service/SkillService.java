package backend.service;


import backend.entity.Skill;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SkillService {

    Skill createSkill(Skill skill);

    public Page<Skill> getAll(Pageable pageable);

    Skill getSkillById(Long id);

    Skill updateSkill(Long id, Skill skill);

    void deleteSkill(Long id);
}

