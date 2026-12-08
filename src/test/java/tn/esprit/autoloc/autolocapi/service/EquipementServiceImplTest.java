package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import tn.esprit.autoloc.autolocapi.domain.Equipement;
import tn.esprit.autoloc.autolocapi.repository.IEquipementRepository;

import static org.mockito.Mockito.mock;

class EquipementServiceImplTest extends AbstractGenericServiceTest<Equipement> {

    @BeforeEach
    void setUp() {
        IEquipementRepository repo = mock(IEquipementRepository.class);
        repository = repo;
        service = new EquipementServiceImpl(repo);
    }

    @Override
    protected Equipement newEntity() {
        return Equipement.builder().libelle("GPS").build();
    }

    @Override
    protected void setId(Equipement entity, Long id) {
        entity.setId(id);
    }
}
