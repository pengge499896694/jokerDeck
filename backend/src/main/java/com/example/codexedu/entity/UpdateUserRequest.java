package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record UpdateUserRequest(
    @NotBlank String nickname,
    @NotBlank String roleName,
    @NotBlank String memberPlan,
    @NotBlank String levelName,
    @NotBlank String status
) {
}
