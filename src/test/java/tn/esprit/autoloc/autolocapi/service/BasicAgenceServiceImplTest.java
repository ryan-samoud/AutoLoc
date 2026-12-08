package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class BasicAgenceServiceImplTest {

    private IAgenceRepository repository;
    private BasicAgenceServiceImpl service;

    @BeforeEach
    void setUp() {
        repository = mock(IAgenceRepository.class);
        service = new BasicAgenceServiceImpl(repository);
    }

    private Agence agence() {
        return Agence.builder().nom("Agence Sfax").ville("Sfax").build();
    }

    @Test
    void createSavesValidAgence() {
        Agence a = agence();
        when(repository.save(a)).thenReturn(a);

        assertSame(a, service.create(a));
    }

    @Test
    void createRejectsAgenceWithId() {
        Agence a = agence();
        a.setId(1L);

        assertThrows(IllegalArgumentException.class, () -> service.create(a));
        verify(repository, never()).save(any());
    }

    @Test
    void createRejectsInvalidAgence() {
        Agence a = Agence.builder().nom(" ").ville("Sfax").build();

        assertThrows(IllegalArgumentException.class, () -> service.create(a));
    }

    @Test
    void findByIdThrowsWhenMissing() {
        when(repository.findById(9L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(9L));
    }

    @Test
    void findAllReturnsAll() {
        when(repository.findAll()).thenReturn(List.of(agence()));

        assertEquals(1, service.findAll().size());
    }

    @Test
    void updateCopiesFieldsAndSaves() {
        Agence existing = agence();
        Agence incoming = Agence.builder().nom("Nouveau").ville("Sousse").adresse("Rue X").telephone("70000000").build();
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        Agence result = service.update(1L, incoming);

        assertEquals("Nouveau", result.getNom());
        assertEquals("Sousse", result.getVille());
        assertEquals("Rue X", result.getAdresse());
    }

    @Test
    void deleteByIdThrowsWhenMissing() {
        when(repository.existsById(9L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(9L));
    }

    @Test
    void deleteByIdDeletesWhenExists() {
        when(repository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void hasVehiculesReflectsContent() {
        Agence a = agence();
        a.setVehicules(Set.of(new Vehicule()));
        when(repository.findById(1L)).thenReturn(Optional.of(a));

        assertTrue(service.hasVehicules(1L));
    }

    @Test
    void updateAvecEmployesIsUnsupported() {
        Agence a = agence();

        assertThrows(UnsupportedOperationException.class, () -> service.updateAvecEmployes(1L, a));
    }
}
