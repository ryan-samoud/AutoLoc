package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.autolocapi.domain.Paiement;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IPaiementRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PaiementServiceImplTest {

    private IPaiementRepository repository;
    private PaiementServiceImpl service;

    @BeforeEach
    void setUp() {
        repository = mock(IPaiementRepository.class);
        service = new PaiementServiceImpl(repository);
    }

    @Test
    void findByIdReturnsPaiement() {
        Paiement paiement = new Paiement();
        when(repository.findById(1L)).thenReturn(Optional.of(paiement));

        assertSame(paiement, service.findById(1L));
    }

    @Test
    void findByIdThrowsWhenMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void findAllReturnsAll() {
        when(repository.findAll()).thenReturn(List.of(new Paiement(), new Paiement()));

        assertEquals(2, service.findAll().size());
    }
}
