package backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.entity.Employment;
@Repository
public interface EmploymentRepository extends JpaRepository<Employment, Long>{

}
