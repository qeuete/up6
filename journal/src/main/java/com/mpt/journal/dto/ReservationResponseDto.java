package com.mpt.journal.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReservationResponseDto(
        Integer id,
        Integer clientId,
        Integer tableId,
        LocalDateTime startTime,
        LocalDateTime endTime,
        int guestsCount,
        String status,
        boolean deleted
) {}