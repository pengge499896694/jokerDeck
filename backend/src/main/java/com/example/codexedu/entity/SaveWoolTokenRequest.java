package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record SaveWoolTokenRequest(
    @NotBlank String name,
    String category,
    String groupName,
    String tokenValue,
    String baseUrl,
    String note,
    String availableModels,
    String modelImage,
    String totalQuota,
    String remainingQuota,
    String status,
    String expiresAt,
    Integer sortOrder
) {
}
