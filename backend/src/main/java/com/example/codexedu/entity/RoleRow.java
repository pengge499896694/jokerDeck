package com.example.codexedu.entity;

import java.util.List;

public record RoleRow(
    long id,
    String code,
    String name,
    String description,
    List<String> permissionCodes
) {
}
