package com.example.codexedu.entity;

public record AnnouncementRow(
    long id,
    String title,
    String category,
    String content,
    String status,
    boolean pinned,
    int readVersion,
    String expiresAt,
    String createdBy,
    int pushCount,
    String lastPushAt,
    int lastPushRecipients,
    String createdAt,
    String updatedAt
) {
}
