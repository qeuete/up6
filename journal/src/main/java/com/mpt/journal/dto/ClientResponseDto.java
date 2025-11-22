package com.mpt.journal.dto;

import java.util.List;

public record ClientResponseDto(
        Integer id,
        String lastName,
        String firstName,
        String middleName,
        String phone,
        boolean deleted
) {}