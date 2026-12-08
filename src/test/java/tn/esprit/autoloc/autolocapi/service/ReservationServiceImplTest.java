package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;

import static org.mockito.Mockito.mock;

class ReservationServiceImplTest extends AbstractGenericServiceTest<Reservation> {

    @BeforeEach
    void setUp() {
        IReservationRepository repo = mock(IReservationRepository.class);
        repository = repo;
        service = new ReservationServiceImpl(repo);
    }

    @Override
    protected Reservation newEntity() {
        return Reservation.builder().statut("CONFIRMEE").build();
    }

    @Override
    protected void setId(Reservation entity, Long id) {
        entity.setId(id);
    }
}
