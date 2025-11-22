package com.mpt.journal.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;

public record TableRequestDto(
        @NotBlank
        @Size(max = 20)
        String tableNumber,

        @Min(1)
        int seats,

        @NotNull
        Integer hallId,

        @NotNull
        Integer waiterId
) {}