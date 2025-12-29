package com.worch.model.dto.request;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "Поле 'phone' обязательно для заполнения")
        String phone,

        @NotBlank(message = "Поле 'password' обязательно для заполнения")
        String password
) {
}
