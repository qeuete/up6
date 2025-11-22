package com.mpt.journal.dto;

public record TableResponseDto(
        Integer id,
        String tableNumber,
        int seats,
        Integer hallId,
        Integer waiterId,
        boolean deleted
) {}