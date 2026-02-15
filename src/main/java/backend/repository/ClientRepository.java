package backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.entity.Client;
@Repository
public interface ClientRepository  extends JpaRepository<Client, Long>{

}
