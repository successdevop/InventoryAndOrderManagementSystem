package com.sioms.repository;


import com.sioms.data.DatabaseEngine;
import com.sioms.interfaces.repository.BaseRepoInterface;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class BaseRepo<T, ID> implements BaseRepoInterface<T, ID> {
    private final Function<T, ID> idExtractor;
    private final Map<ID, T> storage;

    public BaseRepo(Function<T, ID> idExtractor, ConcurrentHashMap<ID, T> storage){
        this.idExtractor = idExtractor;
        this.storage = storage;
    }

    @Override
    public void save(T entity) throws IOException {
        Path filePath = Path.of(entity.getClass().toString().toLowerCase()+".ser");

        DatabaseEngine.saveToFile(entity, filePath);

        ID id = idExtractor.apply(entity);
        storage.put(id, entity);
    }

    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<T> findAll() {
        return List.of();
    }

    @Override
    public boolean update(ID id, T entity) {
        return false;
    }

    @Override
    public boolean delete(ID id) {
        return false;
    }
}