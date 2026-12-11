package com.sioms.repository;

import com.sioms.data.DatabaseEngine;
import com.sioms.interfaces.repository.BaseRepoInterface;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;


public class BaseRepo<T, ID> implements BaseRepoInterface<T, ID> {
    private final Function<T, ID> idExtractor;
    private final ConcurrentMap<ID, T> storage;

    protected BaseRepo(Function<T, ID> idExtractor){
        this.idExtractor = Objects.requireNonNull(idExtractor);
        this.storage = new ConcurrentHashMap<>();
    }

    protected ConcurrentMap<ID, T> getStorage() {
        return storage;
    }

    @Override
    public void save(T entity) throws IOException {
        Path filePath = Path.of(entity.getClass().getSimpleName().toLowerCase()+".ser");

        ID id = idExtractor.apply(entity);
        storage.put(id, entity);
        DatabaseEngine.saveToFile(storage, filePath);
    }

    @Override
    public Optional<T> findById(ID id) {
        if (id == null) return Optional.empty();

        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<T> findAll() {
        return List.copyOf(storage.values());
    }

    @Override
    public boolean update(ID id, T entity) throws IOException {
        if(id == null || entity == null) return false;

        ID entityId = idExtractor.apply(entity);

        if(!Objects.equals(id, entityId)) return false;

        Path filePath = Path.of(entity.getClass().getSimpleName().toLowerCase()+".ser");
        storage.replace(id, entity);
        return DatabaseEngine.updateFile(storage, filePath);
    }

    @Override
    public boolean delete(ID id) throws IOException {
        if(id == null) return false;

        T entity = storage.get(id);
        Path filePath = Path.of(entity.getClass().getSimpleName().toLowerCase()+".ser");

        storage.remove(id);
        return DatabaseEngine.deleteFromFile(storage, filePath);
    }
}