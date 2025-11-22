package com.mpt.journal.service;

import com.mpt.journal.entity.WaiterEntity;

import com.mpt.journal.dto.WaiterRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface WaiterService extends BaseService<WaiterEntity> {
    WaiterEntity saveFromDto(WaiterRequestDto dto);

    WaiterEntity updateFromDto(Integer id, WaiterRequestDto dto);

    Page<WaiterEntity> searchActiveOrDeleted(String keyword, boolean showDeleted, Pageable pageable);

    void restore(Integer id);
}


