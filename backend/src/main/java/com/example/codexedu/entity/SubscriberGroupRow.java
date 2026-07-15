package com.example.codexedu.entity;

import java.util.List;

public record SubscriberGroupRow(
    long id,
    String name,
    int sortOrder,
    int memberCount,
    List<Long> memberIds
) {
}
