package com.example.codexedu.entity;

public record UserRow(
    long id,
    String username,
    String nickname,
    String roleName,
    String memberPlan,
    String memberExpiresAt,
    String levelName,
    String status,
    String email,
    String registeredIp
) {}
