package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public record CreateRoleRequest(
    @NotBlank String code,
    @NotBlank String name,
    @NotBlank String description,
    List<String> permissionCodes
) {
}
