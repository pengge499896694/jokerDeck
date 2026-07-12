package com.example.codexedu.entity;

public record SaveMailSettingRequest(
    boolean enabled,
    String host,
    Integer port,
    String username,
    String password,
    boolean sslEnable,
    String fromName
) {
}
