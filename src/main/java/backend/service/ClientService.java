package backend.service;

import backend.entity.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ClientService {

    Client create(Client client);

    Page<Client> getAll(Pageable pageable);

    Client getById(Long id);

    Client update(Long id, Client client);

    void delete(Long id);
}
