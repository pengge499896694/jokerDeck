package com.example.codexedu.entity;

import java.util.List;

public record NavHomeData(
    List<ToolCategory> categories,
    List<ToolItem> tools,
    List<String> benefits
) {}
