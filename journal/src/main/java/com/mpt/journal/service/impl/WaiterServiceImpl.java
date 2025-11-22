package com.mpt.journal.service.impl;

import com.mpt.journal.dto.WaiterRequestDto;
import com.mpt.journal.entity.WaiterEntity;
import com.mpt.journal.repository.WaiterRepository;
import com.mpt.journal.service.WaiterService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class WaiterServiceImpl implements WaiterService {

    private final WaiterRepository repo;

    public WaiterServiceImpl(WaiterRepository repo) {
        this.repo = repo;
    }

    @Override
    public Page<WaiterEntity> getAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    public Page<WaiterEntity> search(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isEmpty()) {
            return repo.findAll(pageable);
        }
        return repo.findByFullNameContainingIgnoreCase(keyword, pageable);
    }

    @Override
    public WaiterEntity getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void save(WaiterEntity entity) {
        repo.save(entity);
    }

    @Override
    public void deleteLogical(Integer id) {
        repo.findById(id).ifPresent(w -> {
            w.setDeleted(true);
            repo.save(w);
        });
    }

    @Override
    public void deletePhysical(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public WaiterEntity saveFromDto(WaiterRequestDto dto) {
        WaiterEntity w = new WaiterEntity();
        w.setFullName(dto.fullName());
        return repo.save(w);
    }

    @Override
    public WaiterEntity updateFromDto(Integer id, WaiterRequestDto dto) {
        WaiterEntity w = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Waiter not found"));

        w.setFullName(dto.fullName());
        return repo.save(w);
    }

    @Override
    public Page<WaiterEntity> searchActiveOrDeleted(String keyword, boolean showDeleted, Pageable pageable) {
        if (showDeleted) {
            return repo.findByDeletedTrue(pageable);
        }

        if (keyword == null || keyword.isEmpty()) {
            return repo.findByDeletedFalseAndFullNameContainingIgnoreCase("", pageable);
        }

        return repo.findByDeletedFalseAndFullNameContainingIgnoreCase(keyword, pageable);
    }

    @Override
    public void restore(Integer id) {
        repo.findById(id).ifPresent(w -> {
            w.setDeleted(false);
            repo.save(w);
        });
    }

}