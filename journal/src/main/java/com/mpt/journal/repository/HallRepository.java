package com.mpt.journal.repository;

import com.mpt.journal.entity.HallEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface HallRepository extends JpaRepository<HallEntity, Integer> {

    Page<HallEntity> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<HallEntity> findByDeletedFalse(Pageable pageable);
    Page<HallEntity> findByDeletedTrue(Pageable pageable);

    Page<HallEntity> findByNameContainingIgnoreCaseAndDeletedFalse(String name, Pageable pageable);
    Page<HallEntity> findByNameContainingIgnoreCaseAndDeletedTrue(String name, Pageable pageable);

}