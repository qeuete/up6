package com.mpt.journal.service.impl;

import com.mpt.journal.dto.HallRequestDto;
import com.mpt.journal.entity.HallEntity;
import com.mpt.journal.repository.HallRepository;
import com.mpt.journal.service.HallService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class HallServiceImpl implements HallService {

    private final HallRepository hallRepository;

    public HallServiceImpl(HallRepository hallRepository) {
        this.hallRepository = hallRepository;
    }

    @Override
    public Page<HallEntity> getAll(Pageable pageable) {
        return hallRepository.findAll(pageable);
    }

    @Override
    public Page<HallEntity> search(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isEmpty()) {
            return hallRepository.findAll(pageable);
        }
        return hallRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }

    @Override
    public HallEntity getById(Integer id) {
        return hallRepository.findById(id).orElse(null);
    }

    @Override
    public void save(HallEntity entity) {
        if (entity.getId() == null) {
            hallRepository.save(entity);
            return;
        }

        // Для существующей сущности — загружаем, обновляем поля и сохраняем
        HallEntity existing = hallRepository.findById(entity.getId()).orElse(null);
        if (existing == null) {
            hallRepository.save(entity);
            return;
        }

        existing.setName(entity.getName());

        hallRepository.save(existing);
    }


    @Override
    public void deleteLogical(Integer id) {
        hallRepository.findById(id).ifPresent(h -> {
            h.setDeleted(true);
            hallRepository.save(h);
        });
    }

    @Override
    public void deletePhysical(Integer id) {
        hallRepository.deleteById(id);
    }

    @Override
    public HallEntity saveFromDto(HallRequestDto dto) {
        HallEntity hall = new HallEntity();
        hall.setName(dto.name());
        return hallRepository.save(hall);
    }

    @Override
    public HallEntity updateFromDto(Integer id, HallRequestDto dto) {
        HallEntity hall = hallRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hall not found"));

        hall.setName(dto.name());
        return hallRepository.save(hall);
    }

    @Override
    public Page<HallEntity> searchWithDeleted(String keyword, boolean showDeleted, Pageable pageable) {
        if (showDeleted) {
            if (keyword == null || keyword.isEmpty()) {
                return hallRepository.findByDeletedTrue(pageable);
            }
            return hallRepository.findByNameContainingIgnoreCaseAndDeletedTrue(keyword, pageable);
        } else {
            if (keyword == null || keyword.isEmpty()) {
                return hallRepository.findByDeletedFalse(pageable);
            }
            return hallRepository.findByNameContainingIgnoreCaseAndDeletedFalse(keyword, pageable);
        }
    }

    @Override
    public void restore(Integer id) {
        hallRepository.findById(id).ifPresent(h -> {
            h.setDeleted(false);
            hallRepository.save(h);
        });
    }


}