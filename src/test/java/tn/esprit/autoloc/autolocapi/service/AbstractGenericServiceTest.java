package tn.esprit.autoloc.autolocapi.service;

import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import static org.mockito.Mockito.*;

/**
 * Tests CRUD communs a tous les services qui heritent de GenericServiceImpl.
 * Chaque sous-classe fournit le repository (mock), le service et des entites de test.
 */
abstract class AbstractGenericServiceTest<T> {

    protected JpaRepository<T, Long> repository;
    protected GenericServiceImpl<T, Long> service;

    /** Entite valide, sans id. */
    protected abstract T newEntity();

    protected abstract void setId(T entity, Long id);

    /** Entite invalide, ou null si le service accepte toute entite non nulle. */
    protected T invalidEntity() {
        return null;
    }

    @Test
    void createSavesValidEntity() {
        T entity = newEntity();
        when(repository.save(entity)).thenReturn(entity);

        T result = service.create(entity);

        assertSame(entity, result);
        verify(repository).save(entity);
    }

    @Test
    void createRejectsEntityWithId() {
        T entity = newEntity();
        setId(entity, 5L);

        assertThrows(IllegalArgumentException.class, () -> service.create(entity));
        verify(repository, never()).save(any());
    }

    @Test
    void createRejectsInvalidEntity() {
        T invalid = invalidEntity();
        assumeTrue(invalid != null);

        assertThrows(IllegalArgumentException.class, () -> service.create(invalid));
        verify(repository, never()).save(any());
    }

    @Test
    void findByIdReturnsEntity() {
        T entity = newEntity();
        when(repository.findById(1L)).thenReturn(Optional.of(entity));

        assertSame(entity, service.findById(1L));
    }

    @Test
    void findByIdThrowsWhenMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.findById(99L));
    }

    @Test
    void findAllReturnsAll() {
        List<T> all = List.of(newEntity(), newEntity());
        when(repository.findAll()).thenReturn(all);

        assertEquals(2, service.findAll().size());
    }

    @Test
    void updateSavesExistingEntity() {
        T existing = newEntity();
        setId(existing, 1L);
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        T result = service.update(1L, newEntity());

        assertSame(existing, result);
        verify(repository).save(existing);
    }

    @Test
    void updateThrowsWhenMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        T entity = newEntity();
        assertThrows(ResourceNotFoundException.class, () -> service.update(99L, entity));
        verify(repository, never()).save(any());
    }

    @Test
    void updateRejectsInvalidEntity() {
        T invalid = invalidEntity();
        assumeTrue(invalid != null);
        T existing = newEntity();
        setId(existing, 1L);
        when(repository.findById(1L)).thenReturn(Optional.of(existing));

        assertThrows(IllegalArgumentException.class, () -> service.update(1L, invalid));
        verify(repository, never()).save(any());
    }

    @Test
    void deleteByIdDeletesWhenExists() {
        when(repository.existsById(1L)).thenReturn(true);

        service.deleteById(1L);

        verify(repository).deleteById(1L);
    }

    @Test
    void deleteByIdThrowsWhenMissing() {
        when(repository.existsById(99L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> service.deleteById(99L));
        verify(repository, never()).deleteById(any());
    }

    @Test
    void checkRejectsNull() {
        assertFalse(service.check(null, true));
    }

    @Test
    void checkAcceptsValidEntity() {
        assertTrue(service.check(newEntity(), true));
    }
}
