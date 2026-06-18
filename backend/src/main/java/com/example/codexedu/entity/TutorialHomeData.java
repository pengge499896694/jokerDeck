package com.example.codexedu.entity;

import java.util.List;

public record TutorialHomeData(
    List<String> tracks,
    List<CourseRow> courses,
    List<CourseLessonRow> lessons,
    List<String> benefits
) {
}
