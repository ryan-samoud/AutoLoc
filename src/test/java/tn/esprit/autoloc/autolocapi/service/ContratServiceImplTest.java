package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;

import static org.mockito.Mockito.mock;

class ContratServiceImplTest extends AbstractGenericServiceTest<Contrat> {

    @BeforeEach
    void setUp() {
        IContratRepository repo = mock(IContratRepository.class);
        repository = repo;
        service = new ContratServiceImpl(repo);
    }

    @Override
    protected Contrat newEntity() {
        return Contrat.builder().montantTotal(new java.math.BigDecimal("500")).valide(true).build();
    }

    @Override
    protected void setId(Contrat entity, Long id) {
        entity.setId(id);
    }
}
