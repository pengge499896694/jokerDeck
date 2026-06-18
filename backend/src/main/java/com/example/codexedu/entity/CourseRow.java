package com.example.codexedu.entity;

public record CourseRow(
    String track,
    String level,
    String title,
    String description,
    int progress,
    String icon
) {
}
