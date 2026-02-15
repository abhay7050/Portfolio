package backend.controller;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.entity.Skill;
import backend.service.SkillService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/skills")
@RequiredArgsConstructor
public class SkillController {

    private final SkillService service;

    
    
    public SkillController(SkillService service) {
		super();
		this.service = service;
	}

	@PostMapping
	public Skill create(@Valid @RequestBody Skill skill)
	{
        return service.createSkill(skill);
    }

    @GetMapping
    public Page<Skill> getAll(Pageable pageable) {
        return service.getAll(pageable);
    }

    @GetMapping("/{id}")
    public Skill getById(@PathVariable Long id) {
        return service.getSkillById(id);
    }

    @PutMapping("/{id}")
    public Skill update(@PathVariable Long id,
                        @RequestBody Skill skill) {
        return service.updateSkill(id, skill);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteSkill(id);
    }
}
