package com.mpt.journal.service;

import com.mpt.journal.dto.ReservationRequestDto;
import com.mpt.journal.entity.ReservationEntity;

public interface ReservationService extends BaseService<ReservationEntity> {

    ReservationEntity saveFromDto(ReservationRequestDto dto);

    ReservationEntity updateFromDto(Integer id, ReservationRequestDto dto);
}