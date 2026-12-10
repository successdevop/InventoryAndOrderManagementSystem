package com.sioms.interfaces.repository;

import java.io.IOException;
import java.util.List;
import java.util.Optional;


public interface BaseRepoInterface<T, ID>{
    void save(T entity) throws IOException;

    Optional<T> findById(ID id);

    List<T> findAll();

    boolean update(ID id, T entity) throws IOException;

    boolean delete(ID id) throws IOException;
}