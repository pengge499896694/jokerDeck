package com.example.codexedu.entity;

public record WoolTokenRow(
    long id,
    String name,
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
    int sortOrder,
    String createdAt,
    String updatedAt
) {
}
