package com.mpt.journal.dto;

public record HallResponseDto(
        Integer id,
        String name,
        int tablesCount,
        boolean deleted
) {}
