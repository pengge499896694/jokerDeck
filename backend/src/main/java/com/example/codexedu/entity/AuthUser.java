package com.example.codexedu.entity;

public record AuthUser(
    long id,
    String username,
    String nickname,
    String roleName,
    String memberPlan,
    String memberExpiresAt,
    String levelName,
    String token
) {
}
