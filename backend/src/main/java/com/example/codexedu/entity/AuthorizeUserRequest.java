package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record AuthorizeUserRequest(@NotBlank String roleName) {
}
