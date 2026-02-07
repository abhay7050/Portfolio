package backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.entity.*;
@Repository
public interface ProjectRepository extends JpaRepository<Project,Long>{

}
