package com.example.codexedu.entity;

public record RedeemCodeRow(
    long id,
    String code,
    String planName,
    String assignedBy,
    String status,
    String expiresAt
) {
}
