package com.example.codexedu.mapper;

import com.example.codexedu.entity.KnowledgeRow;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface KnowledgeMapper {
    String COLS = "id, title, category, summary, content, status, sort_order, created_by, "
        + "DATE_FORMAT(created_at, '%Y-%m-%d %H:%i') AS created_at, DATE_FORMAT(updated_at, '%Y-%m-%d %H:%i') AS updated_at";

    // 列表用：不含 content 大字段，避免列表查询慢
    String LIST_COLS = "id, title, category, summary, '' AS content, status, sort_order, created_by, "
        + "DATE_FORMAT(created_at, '%Y-%m-%d %H:%i') AS created_at, DATE_FORMAT(updated_at, '%Y-%m-%d %H:%i') AS updated_at";

    @Select("SELECT " + LIST_COLS + " FROM knowledge_articles ORDER BY sort_order ASC, id DESC")
    List<KnowledgeRow> findAll();

    @Select("SELECT " + COLS + " FROM knowledge_articles WHERE status = '有效' ORDER BY sort_order ASC, id DESC")
    List<KnowledgeRow> findActive();

    @Select("SELECT " + COLS + " FROM knowledge_articles WHERE id = #{id}")
    KnowledgeRow findById(long id);

    @Insert("INSERT INTO knowledge_articles (title, category, summary, content, status, sort_order, created_by) "
        + "VALUES (#{title}, #{category}, #{summary}, #{content}, #{status}, #{sortOrder}, #{createdBy})")
    int insert(@Param("title") String title, @Param("category") String category, @Param("summary") String summary,
               @Param("content") String content, @Param("status") String status,
               @Param("sortOrder") int sortOrder, @Param("createdBy") String createdBy);

    @Select("SELECT LAST_INSERT_ID()")
    long lastInsertId();

    @Update("UPDATE knowledge_articles SET title=#{title}, category=#{category}, summary=#{summary}, "
        + "content=#{content}, status=#{status}, sort_order=#{sortOrder} WHERE id=#{id}")
    int update(@Param("id") long id, @Param("title") String title, @Param("category") String category,
               @Param("summary") String summary, @Param("content") String content,
               @Param("status") String status, @Param("sortOrder") int sortOrder);

    @Update("UPDATE knowledge_articles SET status=#{status} WHERE id=#{id}")
    int updateStatus(@Param("id") long id, @Param("status") String status);

    @Delete("DELETE FROM knowledge_articles WHERE id = #{id}")
    int delete(long id);
}
