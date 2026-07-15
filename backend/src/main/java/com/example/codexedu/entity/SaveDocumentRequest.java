package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record SaveDocumentRequest(
    @NotBlank String title,
    @NotBlank String category,
    @NotBlank String content,
    String status,
    String createdBy
) {
}
