package com.example.codexedu.mapper;

import com.example.codexedu.entity.DocumentRow;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DocumentMapper {
    String COLS = "id, title, category, content, status, push_count, "
        + "DATE_FORMAT(last_push_at, '%Y-%m-%d %H:%i') AS last_push_at, last_push_recipients, created_by, "
        + "DATE_FORMAT(created_at, '%Y-%m-%d %H:%i') AS created_at, DATE_FORMAT(updated_at, '%Y-%m-%d %H:%i') AS updated_at";

    // 列表用：不含 content 大字段，避免列表查询慢
    String LIST_COLS = "id, title, category, '' AS content, status, push_count, "
        + "DATE_FORMAT(last_push_at, '%Y-%m-%d %H:%i') AS last_push_at, last_push_recipients, created_by, "
        + "DATE_FORMAT(created_at, '%Y-%m-%d %H:%i') AS created_at, DATE_FORMAT(updated_at, '%Y-%m-%d %H:%i') AS updated_at";

    @Select("SELECT " + LIST_COLS + " FROM documents ORDER BY id DESC")
    List<DocumentRow> findAll();

    @Select("SELECT " + COLS + " FROM documents WHERE status = '有效' ORDER BY id DESC")
    List<DocumentRow> findActive();

    @Select("SELECT " + COLS + " FROM documents WHERE id = #{id}")
    DocumentRow findById(long id);

    @Insert("INSERT INTO documents (title, category, content, status, created_by) VALUES (#{title}, #{category}, #{content}, #{status}, #{createdBy})")
    int insert(@Param("title") String title, @Param("category") String category, @Param("content") String content,
               @Param("status") String status, @Param("createdBy") String createdBy);

    @Select("SELECT LAST_INSERT_ID()")
    long lastInsertId();

    @Update("UPDATE documents SET title=#{title}, category=#{category}, content=#{content}, status=#{status} WHERE id=#{id}")
    int update(@Param("id") long id, @Param("title") String title, @Param("category") String category,
               @Param("content") String content, @Param("status") String status);

    @Update("UPDATE documents SET status=#{status} WHERE id=#{id}")
    int updateStatus(@Param("id") long id, @Param("status") String status);

    @Update("UPDATE documents SET push_count = push_count + 1, last_push_at = NOW(), last_push_recipients = #{recipients} WHERE id = #{id}")
    int recordPush(@Param("id") long id, @Param("recipients") int recipients);

    @Delete("DELETE FROM documents WHERE id = #{id}")
    int delete(long id);
}
