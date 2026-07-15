package com.example.codexedu.entity;

/** 站点介绍：单行配置，前台「网站介绍」弹框展示。 */
public record SiteSettingRow(
    long id,
    String introTitle,
    String introContent,
    String updatedAt
) {
}
