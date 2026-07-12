package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record SendCodeRequest(
    @NotBlank String email
) {
}
