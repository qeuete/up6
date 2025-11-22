package com.mpt.journal.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReservationRequestDto(
        Integer clientId,
        Integer tableId,
        LocalDateTime startTime,
        LocalDateTime endTime,
        int guestsCount
) {}
