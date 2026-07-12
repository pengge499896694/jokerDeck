package com.example.codexedu.entity;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record ExtendMemberRequest(
    @Min(1) int amount,
    String unit,        // day / month / year，缺省按 day
    @NotBlank String planName
) {}
