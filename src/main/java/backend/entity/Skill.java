package backend.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Skill {
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;
	    
	    @Min(0)
	    @Max(100)
	    private Integer proficiency;
	    
	    
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public Integer getProficiency() {
			return proficiency;
		}
		public void setProficiency(Integer proficiency) {
			this.proficiency = proficiency;
		}
		@JsonIgnore
		@ManyToMany(mappedBy = "skills")
		private List<Project> projects;

}
