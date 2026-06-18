package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
    @NotBlank String username,
    @NotBlank String password,
    @NotBlank String nickname,
    @NotBlank String email
) {}
