package com.mpt.journal.dto;

import java.time.LocalDateTime;

public record UserResponseDto(
        Integer id,
        String username,
        boolean active,
        Integer roleId,
        LocalDateTime lastActivity
) {}
