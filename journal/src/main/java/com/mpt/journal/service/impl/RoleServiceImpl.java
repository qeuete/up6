package com.mpt.journal.service.impl;

import com.mpt.journal.entity.RoleEntity;
import com.mpt.journal.repository.RoleRepository;
import com.mpt.journal.service.RoleService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository repo;

    public RoleServiceImpl(RoleRepository repo) {
        this.repo = repo;
    }

    @Override
    public Page<RoleEntity> getAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    public Page<RoleEntity> searchActiveOrDeleted(String keyword, boolean showDeleted, Pageable pageable) {
        if (showDeleted) {
            return repo.findByDeletedTrue(pageable);
        }

        if (keyword == null || keyword.isEmpty()) {
            return repo.findByDeletedFalseAndNameContainingIgnoreCase("", pageable);
        }

        return repo.findByDeletedFalseAndNameContainingIgnoreCase(keyword, pageable);
    }

    @Override
    public RoleEntity getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void save(RoleEntity role) {
        repo.save(role);
    }

    @Override
    public void deleteLogical(Integer id) {
        repo.findById(id).ifPresent(r -> {
            r.setDeleted(true);
            repo.save(r);
        });
    }

    @Override
    public void deletePhysical(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public void restore(Integer id) {
        repo.findById(id).ifPresent(r -> {
            r.setDeleted(false);
            repo.save(r);
        });
    }
}
