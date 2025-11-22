package com.mpt.journal.repository;

import com.mpt.journal.entity.RoleEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;


@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, Integer> {

    Optional<RoleEntity> findByName(String name);

    Page<RoleEntity> findByDeletedFalseAndNameContainingIgnoreCase(String name, Pageable pageable);

    Page<RoleEntity> findByDeletedTrue(Pageable pageable);

    Page<RoleEntity> findByNameContainingIgnoreCase(String name, Pageable pageable);
}