package com.example.codexedu.entity;

public record DocumentRow(
    long id,
    String title,
    String category,
    String content,
    String status,
    int pushCount,
    String lastPushAt,
    int lastPushRecipients,
    String createdBy,
    String createdAt,
    String updatedAt
) {
}
