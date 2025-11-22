package com.mpt.journal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record ClientRequestDto(
        @NotBlank
        @Size(min = 2, max = 100)
        String lastName,

        @NotBlank
        @Size(min = 2, max = 100)
        String firstName,

        String middleName,

        @NotBlank
        @Pattern(regexp = "\\+?[0-9]{10,20}")
        String phone
) {}