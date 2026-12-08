package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.repository.IClientRepository;

import static org.mockito.Mockito.mock;

class ClientServiceImplTest extends AbstractGenericServiceTest<Client> {

    @BeforeEach
    void setUp() {
        IClientRepository repo = mock(IClientRepository.class);
        repository = repo;
        service = new ClientServiceImpl(repo);
    }

    @Override
    protected Client newEntity() {
        return Client.builder().nom("Ben Ali").prenom("Sami").email("sami@test.tn").build();
    }

    @Override
    protected void setId(Client entity, Long id) {
        entity.setId(id);
    }
}
