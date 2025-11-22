package com.mpt.journal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record HallRequestDto(
        @NotBlank
        @Size(min = 2, max = 100)
        String name
) {}