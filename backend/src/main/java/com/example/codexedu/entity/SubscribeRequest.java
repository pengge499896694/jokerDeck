package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record SubscribeRequest(
    @NotBlank String email,
    @NotBlank String code
) {
}
