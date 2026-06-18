package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record CreateRedeemCodeRequest(
    @NotBlank String code,
    @NotBlank String planName,
    @NotBlank String assignedBy,
    @NotBlank String expiresAt
) {
}
