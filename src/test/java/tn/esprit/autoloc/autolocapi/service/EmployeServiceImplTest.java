package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import tn.esprit.autoloc.autolocapi.domain.Employe;
import tn.esprit.autoloc.autolocapi.repository.IEmployeRepository;

import static org.mockito.Mockito.mock;

class EmployeServiceImplTest extends AbstractGenericServiceTest<Employe> {

    @BeforeEach
    void setUp() {
        IEmployeRepository repo = mock(IEmployeRepository.class);
        repository = repo;
        service = new EmployeServiceImpl(repo);
    }

    @Override
    protected Employe newEntity() {
        return Employe.builder().nom("Trabelsi").prenom("Amine").build();
    }

    @Override
    protected void setId(Employe entity, Long id) {
        entity.setId(id);
    }

    @Override
    protected Employe invalidEntity() {
        return Employe.builder().nom("Trabelsi").prenom("  ").build();
    }
}
