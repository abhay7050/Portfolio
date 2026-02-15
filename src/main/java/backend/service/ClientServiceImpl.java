package backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import backend.entity.Client;
import backend.repository.ClientRepository;
@Service
public class ClientServiceImpl implements ClientService{
	 private final ClientRepository repository;

	 
	 
	    public ClientServiceImpl(ClientRepository repository) {
		super();
		this.repository = repository;
	}

		@Override
	    public Client create(Client client) {
	        return repository.save(client);
	    }

	    @Override
	    public Page<Client> getAll(Pageable pageable) {
	        return repository.findAll(pageable);
	    }

	    @Override
	    public Client getById(Long id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Client not found"));
	    }

	    @Override
	    public Client update(Long id, Client client) {

	        Client existing = getById(id);
	        existing.setName(client.getName());
	        existing.setIndustry(client.getIndustry());

	        return repository.save(existing);
	    }

	    @Override
	    public void delete(Long id) {
	        repository.deleteById(id);
	    }
}
