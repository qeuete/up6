package com.mpt.journal.repository;

import com.mpt.journal.entity.WaiterEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface WaiterRepository extends JpaRepository<WaiterEntity, Integer> {

    Page<WaiterEntity> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable);
    Page<WaiterEntity> findByDeletedFalseAndFullNameContainingIgnoreCase(String fullName, Pageable pageable);
    Page<WaiterEntity> findByDeletedTrue(Pageable pageable);


}