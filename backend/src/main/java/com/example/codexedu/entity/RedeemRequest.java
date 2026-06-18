package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record RedeemRequest(
    @NotBlank String code,
    @NotBlank String username
) {
}
