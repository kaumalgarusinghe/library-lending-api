package com.iit.library.repository;

import java.util.List;
import java.util.Optional;

public interface CrudStore<T, ID> {
    List<T> findAll();
    Optional<T> findById(ID id);
    T save(T item);
    void deleteById(ID id);
}
