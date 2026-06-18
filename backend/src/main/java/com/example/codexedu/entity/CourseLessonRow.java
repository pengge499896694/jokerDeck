package com.example.codexedu.entity;

import java.util.List;

public record CourseLessonRow(
    long id,
    String track,
    String title,
    String difficulty,
    String requiredPlan,
    String summary,
    List<String> steps
) {
}
