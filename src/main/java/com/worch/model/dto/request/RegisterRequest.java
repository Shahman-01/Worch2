package com.worch.model.dto.request;

import jakarta.validation.constraints.*;

public record RegisterRequest(
        @NotBlank(message = "Поле 'phone' обязательно")
        String phone,

        @NotBlank(message = "Поле 'login' обязательно")
        String login,

        @NotBlank(message = "Поле 'password' обязательно")
        String password,

        @Email(message = "Некорректный email")
        @NotBlank(message = "Поле 'email' обязательно")
        String email,

        @NotBlank(message = "Поле 'firstName' обязательно")
        String firstName,

        @NotBlank(message = "Поле 'lastName' обязательно")
        String lastName
) {}
