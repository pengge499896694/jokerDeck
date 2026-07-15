package com.example.codexedu.mapper;

import com.example.codexedu.entity.AnnouncementRow;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface AnnouncementMapper {
    String COLS = "id, title, category, content, status, pinned, read_version, DATE_FORMAT(expires_at, '%Y-%m-%d %H:%i') AS expires_at, created_by, "
        + "push_count, DATE_FORMAT(last_push_at, '%Y-%m-%d %H:%i') AS last_push_at, last_push_recipients, "
        + "DATE_FORMAT(created_at, '%Y-%m-%d %H:%i') AS created_at, DATE_FORMAT(updated_at, '%Y-%m-%d %H:%i') AS updated_at";

    // List queries skip the large content field because rich text may include base64 images.
    String LIST_COLS = "id, title, category, '' AS content, status, pinned, read_version, DATE_FORMAT(expires_at, '%Y-%m-%d %H:%i') AS expires_at, created_by, "
        + "push_count, DATE_FORMAT(last_push_at, '%Y-%m-%d %H:%i') AS last_push_at, last_push_recipients, "
        + "DATE_FORMAT(created_at, '%Y-%m-%d %H:%i') AS created_at, DATE_FORMAT(updated_at, '%Y-%m-%d %H:%i') AS updated_at";

    @Select("SELECT " + LIST_COLS + " FROM announcements ORDER BY pinned DESC, id DESC")
    List<AnnouncementRow> findAll();

    @Select("SELECT " + COLS + " FROM announcements WHERE status = '有效' ORDER BY pinned DESC, id DESC")
    List<AnnouncementRow> findActive();

    @Select("SELECT " + COLS + " FROM announcements WHERE id = #{id}")
    AnnouncementRow findById(long id);

    @Insert("INSERT INTO announcements (title, category, content, status, pinned, read_version, expires_at, created_by) VALUES (#{title}, #{category}, #{content}, #{status}, #{pinned}, 1, #{expiresAt}, #{createdBy})")
    int insert(@Param("title") String title, @Param("category") String category, @Param("content") String content,
               @Param("status") String status, @Param("pinned") boolean pinned, @Param("expiresAt") String expiresAt,
               @Param("createdBy") String createdBy);

    @Select("SELECT LAST_INSERT_ID()")
    long lastInsertId();

    @Update("UPDATE announcements SET title=#{title}, category=#{category}, content=#{content}, status=#{status}, pinned=#{pinned}, expires_at=#{expiresAt} WHERE id=#{id}")
    int update(@Param("id") long id, @Param("title") String title, @Param("category") String category,
               @Param("content") String content, @Param("status") String status, @Param("pinned") boolean pinned,
               @Param("expiresAt") String expiresAt);

    @Update("UPDATE announcements SET status=#{status} WHERE id=#{id}")
    int updateStatus(@Param("id") long id, @Param("status") String status);

    @Update("UPDATE announcements SET pinned=#{pinned} WHERE id=#{id}")
    int updatePinned(@Param("id") long id, @Param("pinned") boolean pinned);

    @Update("UPDATE announcements SET read_version = read_version + 1 WHERE id=#{id}")
    int bumpReadVersion(@Param("id") long id);

    @Update("UPDATE announcements SET status='已失效' WHERE status='有效' AND expires_at IS NOT NULL AND expires_at < NOW()")
    int expireOverdue();

    @Update("UPDATE announcements SET push_count = push_count + 1, last_push_at = NOW(), last_push_recipients = #{recipients} WHERE id = #{id}")
    int recordPush(@Param("id") long id, @Param("recipients") int recipients);

    @Delete("DELETE FROM announcements WHERE id = #{id}")
    int delete(long id);
}
