package com.example.codexedu.entity;

public record SubscriberRow(
    long id,
    String email,
    String status,
    String createdAt
) {
}
