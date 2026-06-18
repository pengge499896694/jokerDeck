package com.example.codexedu.entity;

public record MemberPlan(
    long id,
    String code,
    String name,
    int days,
    String description
) {
}
