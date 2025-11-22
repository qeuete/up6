package com.mpt.journal.repository;

import com.mpt.journal.entity.ReservationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<ReservationEntity, Integer> {

    List<ReservationEntity> findByTableId(Integer tableId);

    List<ReservationEntity> findByClientId(Integer clientId);

    List<ReservationEntity> findByStartTimeBetween(LocalDateTime start, LocalDateTime end);

    List<ReservationEntity> findByStatus(String status);
}