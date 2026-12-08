package tn.esprit.autoloc.autolocapi.service;



public interface IWriteGenericService<T, K> {
    T create(T entity);
    T update(K k, T entity);
    void deleteById(K k);
}