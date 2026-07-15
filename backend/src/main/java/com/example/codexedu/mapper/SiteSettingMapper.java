package com.example.codexedu.mapper;

import com.example.codexedu.entity.SiteSettingRow;
import org.apache.ibatis.annotations.*;

@Mapper
public interface SiteSettingMapper {
    @Select("SELECT id, intro_title AS introTitle, intro_content AS introContent, "
        + "DATE_FORMAT(updated_at, '%Y-%m-%d %H:%i') AS updatedAt FROM site_settings WHERE id = 1")
    SiteSettingRow find();

    @Update("UPDATE site_settings SET intro_title=#{introTitle}, intro_content=#{introContent} WHERE id = 1")
    int update(@Param("introTitle") String introTitle, @Param("introContent") String introContent);

    // 保底：id=1 单例行缺失时补建，确保 update(... WHERE id=1) 一定命中
    @Insert("INSERT INTO site_settings (id, intro_title, intro_content) "
        + "SELECT 1, '网站介绍', '' FROM DUAL "
        + "WHERE NOT EXISTS (SELECT 1 FROM site_settings WHERE id = 1)")
    int ensureSingleton();
}
