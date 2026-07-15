package com.example.codexedu.entity;

import jakarta.validation.constraints.NotBlank;

public record SaveAnnouncementRequest(
    @NotBlank String title,
    @NotBlank String category,
    @NotBlank String content,
    String status,
    Boolean pinned,
    String expiresAt,
    String createdBy,
    // 发布时是否同时邮件推送给订阅者；为 null 时按“不推送”处理，需显式传 true 才发
    Boolean pushEmail
) {
}
