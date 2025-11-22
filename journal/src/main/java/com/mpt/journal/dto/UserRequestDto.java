package com.mpt.journal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequestDto(
        @NotBlank @Size(min = 3, max = 100)
        String username,

        @NotBlank @Size(min = 8, message = "Пароль должен быть не менее 8 символов")
        String password,

        @NotBlank
        String role

) {}
