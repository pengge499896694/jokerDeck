package com.example.codexedu.entity;

/** 知识教学文章：名词科普/概念讲解（如「K12 是什么」）。后台可维护，前台免费查看。 */
public record KnowledgeRow(
    long id,
    String title,
    String category,
    String summary,
    String content,
    String status,
    int sortOrder,
    String createdBy,
    String createdAt,
    String updatedAt
) {
}
