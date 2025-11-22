package com.mpt.journal.service;

import com.mpt.journal.entity.RoleEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RoleService {

    Page<RoleEntity> getAll(Pageable pageable);

    Page<RoleEntity> searchActiveOrDeleted(String keyword, boolean showDeleted, Pageable pageable);

    RoleEntity getById(Integer id);

    void save(RoleEntity role);

    void deleteLogical(Integer id);

    void deletePhysical(Integer id);

    void restore(Integer id);
}
