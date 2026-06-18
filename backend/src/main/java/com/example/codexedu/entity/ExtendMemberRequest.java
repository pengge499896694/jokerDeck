package com.example.codexedu.entity;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record ExtendMemberRequest(
    @Min(1) int days,
    @NotBlank String planName
) {}
