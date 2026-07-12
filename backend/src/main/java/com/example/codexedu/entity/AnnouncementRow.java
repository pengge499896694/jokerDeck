package com.example.codexedu.entity;

public record AnnouncementRow(
    long id,
    String title,
    String category,
    String content,
    String status,
    String expiresAt,
    String createdBy,
    String createdAt,
    String updatedAt
) {
}
