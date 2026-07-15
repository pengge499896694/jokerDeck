package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record SaveKnowledgeRequest(
    @NotBlank String title,
    String category,
    String summary,
    String content,
    String status,
    Integer sortOrder,
    String createdBy
) {
}
