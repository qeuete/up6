package com.mpt.journal.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface BaseService<T> {
    Page<T> getAll(Pageable pageable);

    Page<T> search(String keyword, Pageable pageable);

    T getById(Integer id);

    void save(T entity);

    void deleteLogical(Integer id);

    void deletePhysical(Integer id);
}