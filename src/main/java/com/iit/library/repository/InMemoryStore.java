package com.iit.library.repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class InMemoryStore<T> implements CrudStore<T, Long> {

    private final Map<Long, T> items = new LinkedHashMap<>();
    private long nextId = 1;

    protected abstract Long getId(T item);

    protected abstract void setId(T item, Long id);

    @Override
    public List<T> findAll() {
        return new ArrayList<>(items.values());
    }

    @Override
    public Optional<T> findById(Long id) {
        return Optional.ofNullable(items.get(id));
    }

    @Override
    public T save(T item) {
        if (getId(item) == null) {
            setId(item, nextId);
            nextId++;
        }
        items.put(getId(item), item);
        return item;
    }

    @Override
    public void deleteById(Long id) {
        items.remove(id);
    }
}