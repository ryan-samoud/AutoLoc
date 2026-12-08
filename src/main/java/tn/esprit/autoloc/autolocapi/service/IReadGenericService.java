package tn.esprit.autoloc.autolocapi.service;

import java.util.List;

public interface IReadGenericService<T, K> {

    T findById(K id);
    List<T> findAll();
}