package com.mpt.journal.service;

import com.mpt.journal.dto.HallRequestDto;
import com.mpt.journal.entity.HallEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
public interface HallService extends BaseService<HallEntity> {

    HallEntity saveFromDto(HallRequestDto dto);

    HallEntity updateFromDto(Integer id, HallRequestDto dto);
    void restore(Integer id);

    Page<HallEntity> searchWithDeleted(String keyword, boolean showDeleted, Pageable pageable);

}