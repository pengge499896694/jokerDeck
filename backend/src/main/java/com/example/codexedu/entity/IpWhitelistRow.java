package com.example.codexedu.entity;

public record IpWhitelistRow(
    long id,
    String ip,
    String note,
    String createdBy,
    String createdAt
) {}
