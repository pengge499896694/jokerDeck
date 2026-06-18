package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(
    @NotBlank String username,
    @NotBlank String nickname,
    @NotBlank String roleName,
    @NotBlank String memberPlan,
    @NotBlank String levelName,
    String email
) {}
