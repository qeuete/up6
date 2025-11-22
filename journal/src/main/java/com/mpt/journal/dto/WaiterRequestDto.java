package com.mpt.journal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record WaiterRequestDto(
        @NotBlank
        @Size(min = 5, max = 150)
        String fullName
) {}