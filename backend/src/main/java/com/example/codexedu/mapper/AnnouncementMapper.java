package com.example.codexedu.mapper;

import com.example.codexedu.entity.AnnouncementRow;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AnnouncementMapper {
    String COLS = "id, title, category, content, status, DATE_FORMAT(expires_at, '%Y-%m-%d %H:%i') AS expires_at, created_by, "
        + "push_count, DATE_FORMAT(last_push_at, '%Y-%m-%d %H:%i') AS last_push_at, last_push_recipients, "
        + "DATE_FORMAT(created_at, '%Y-%m-%d %H:%i') AS created_at, DATE_FORMAT(updated_at, '%Y-%m-%d %H:%i') AS updated_at";

    // 列表用：不含 content 大字段（正文可能内嵌 base64 图片达数 MB，列表不需要），避免列表查询慢
    String LIST_COLS = "id, title, category, '' AS content, status, DATE_FORMAT(expires_at, '%Y-%m-%d %H:%i') AS expires_at, created_by, "
        + "push_count, DATE_FORMAT(last_push_at, '%Y-%m-%d %H:%i') AS last_push_at, last_push_recipients, "
        + "DATE_FORMAT(created_at, '%Y-%m-%d %H:%i') AS created_at, DATE_FORMAT(updated_at, '%Y-%m-%d %H:%i') AS updated_at";

    @Select("SELECT " + LIST_COLS + " FROM announcements ORDER BY id DESC")
    List<AnnouncementRow> findAll();

    @Select("SELECT " + COLS + " FROM announcements WHERE status = '有效' ORDER BY id DESC")
    List<AnnouncementRow> findActive();

    @Select("SELECT " + COLS + " FROM announcements WHERE id = #{id}")
    AnnouncementRow findById(long id);

    @Insert("INSERT INTO announcements (title, category, content, status, expires_at, created_by) VALUES (#{title}, #{category}, #{content}, #{status}, #{expiresAt}, #{createdBy})")
    int insert(@Param("title") String title, @Param("category") String category, @Param("content") String content,
               @Param("status") String status, @Param("expiresAt") String expiresAt, @Param("createdBy") String createdBy);

    @Select("SELECT LAST_INSERT_ID()")
    long lastInsertId();

    @Update("UPDATE announcements SET title=#{title}, category=#{category}, content=#{content}, status=#{status}, expires_at=#{expiresAt} WHERE id=#{id}")
    int update(@Param("id") long id, @Param("title") String title, @Param("category") String category,
               @Param("content") String content, @Param("status") String status, @Param("expiresAt") String expiresAt);

    @Update("UPDATE announcements SET status=#{status} WHERE id=#{id}")
    int updateStatus(@Param("id") long id, @Param("status") String status);

    @Update("UPDATE announcements SET status='已失效' WHERE status='有效' AND expires_at IS NOT NULL AND expires_at < NOW()")
    int expireOverdue();

    // 记录一次推送：累加次数、更新最近推送时间与人数
    @Update("UPDATE announcements SET push_count = push_count + 1, last_push_at = NOW(), last_push_recipients = #{recipients} WHERE id = #{id}")
    int recordPush(@Param("id") long id, @Param("recipients") int recipients);

    @Delete("DELETE FROM announcements WHERE id = #{id}")
    int delete(long id);
}
