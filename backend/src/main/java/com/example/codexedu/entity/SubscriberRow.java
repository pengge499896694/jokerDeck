package com.example.codexedu.entity;

public record SubscriberRow(
    long id,
    String email,
    String remark,
    String status,
    String createdAt
) {
}
