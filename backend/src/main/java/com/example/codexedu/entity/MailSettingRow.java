package com.example.codexedu.entity;

public record MailSettingRow(
    long id,
    boolean enabled,
    String host,
    int port,
    String username,
    String password,
    boolean sslEnable,
    String fromName,
    String updatedAt
) {
}
