package com.mpt.journal.service;

import com.mpt.journal.dto.TableRequestDto;
import com.mpt.journal.entity.TableRestaurantEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TableRestaurantService {

    Page<TableRestaurantEntity> getAll(Pageable pageable);

    // 👇 два метода search — с showDeleted и без
    Page<TableRestaurantEntity> search(String keyword, Pageable pageable);
    Page<TableRestaurantEntity> search(String keyword, Pageable pageable, boolean showDeleted);

    TableRestaurantEntity getById(Integer id);

    void save(TableRestaurantEntity entity);

    // 👇 методы удаления
    void deleteLogical(Integer id);
    void deletePhysical(Integer id);

    // 👇 метод восстановления
    void restore(Integer id);

    // 👇 DTO методы
    TableRestaurantEntity saveFromDto(TableRequestDto dto);
    TableRestaurantEntity updateFromDto(Integer id, TableRequestDto dto);
}
