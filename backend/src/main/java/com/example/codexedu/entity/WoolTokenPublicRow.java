package com.example.codexedu.entity;

/** 前台展示用的羊毛 token：不含完整明文 token，仅给遮掩后的预览，防爬取滥用。 */
public record WoolTokenPublicRow(
    long id,
    String name,
    String category,
    String groupName,
    String tokenMasked,
    String baseUrl,
    String note,
    String availableModels,
    String modelImage,
    String totalQuota,
    String remainingQuota,
    String status,
    String expiresAt
) {
}
