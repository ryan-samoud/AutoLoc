package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import tn.esprit.autoloc.autolocapi.domain.Maintenance;
import tn.esprit.autoloc.autolocapi.repository.IMaintenanceRepository;

import static org.mockito.Mockito.mock;

class MaintenanceServiceImplTest extends AbstractGenericServiceTest<Maintenance> {

    @BeforeEach
    void setUp() {
        IMaintenanceRepository repo = mock(IMaintenanceRepository.class);
        repository = repo;
        service = new MaintenanceServiceImpl(repo);
    }

    @Override
    protected Maintenance newEntity() {
        return Maintenance.builder().description("Vidange").build();
    }

    @Override
    protected void setId(Maintenance entity, Long id) {
        entity.setId(id);
    }
}
