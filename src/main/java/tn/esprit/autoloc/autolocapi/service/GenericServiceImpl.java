package tn.esprit.autoloc.autolocapi.service;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;

import java.util.List;

public abstract class GenericServiceImpl<T, K> implements IGenericService<T, K> {

    protected final JpaRepository<T, K> repository;

    protected GenericServiceImpl(JpaRepository<T, K> repository) {
        this.repository = repository;
    }

    protected abstract String getEntityName();
    protected abstract K getId(T entity);
    protected abstract void setFields(T source, T target);

    @Override
    public T create(T entity) {
        if (getId(entity) != null) {
            throw new IllegalArgumentException("Id must be null for a new " + getEntityName());
        }
        if (!check(entity, true)) {
            throw new IllegalArgumentException("Invalid " + getEntityName());
        }
        return repository.save(entity);
    }

    @Override
    public T findById(K id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(getEntityName(), String.valueOf(id)));
    }

    @Override
    public List<T> findAll() {
        return repository.findAll();
    }

    @Override
    public T update(K id, T entity) {
        T existing = findById(id);
        if (!check(entity, false)) {
            throw new IllegalArgumentException("Invalid " + getEntityName());
        }
        setFields(entity, existing);
        return repository.save(existing);
    }

    @Override
    public void deleteById(K id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(getEntityName(), String.valueOf(id));
        }
        repository.deleteById(id);
    }
}