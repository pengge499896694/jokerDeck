package com.example.codexedu.mapper;

import com.example.codexedu.entity.WoolTokenRow;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface WoolTokenMapper {
    String COLS = "id, name, category, group_name, token_value, base_url, note, available_models, model_image, total_quota, remaining_quota, status, expires_at, sort_order, "
        + "DATE_FORMAT(created_at, '%Y-%m-%d %H:%i') AS created_at, DATE_FORMAT(updated_at, '%Y-%m-%d %H:%i') AS updated_at";

    @Select("SELECT " + COLS + " FROM wool_tokens ORDER BY sort_order ASC, id DESC")
    List<WoolTokenRow> findAll();

    @Select("SELECT " + COLS
        + " FROM wool_tokens WHERE status = '可用' AND (expires_at IS NULL OR expires_at > NOW()) ORDER BY sort_order ASC, id DESC")
    List<WoolTokenRow> findActivePublic();

    @Select("SELECT " + COLS + " FROM wool_tokens ORDER BY sort_order ASC, id DESC")
    List<WoolTokenRow> findAllDetail();

    @Select("SELECT " + COLS + " FROM wool_tokens WHERE id = #{id}")
    WoolTokenRow findById(long id);

    @Insert("INSERT INTO wool_tokens (name, category, group_name, token_value, base_url, note, available_models, model_image, total_quota, remaining_quota, status, expires_at, sort_order) "
        + "VALUES (#{name}, #{category}, #{groupName}, #{tokenValue}, #{baseUrl}, #{note}, #{availableModels}, #{modelImage}, #{totalQuota}, #{remainingQuota}, #{status}, #{expiresAt}, #{sortOrder})")
    int insert(@Param("name") String name, @Param("category") String category, @Param("groupName") String groupName,
               @Param("tokenValue") String tokenValue, @Param("baseUrl") String baseUrl, @Param("note") String note,
               @Param("availableModels") String availableModels, @Param("modelImage") String modelImage,
               @Param("totalQuota") String totalQuota, @Param("remainingQuota") String remainingQuota,
               @Param("status") String status, @Param("expiresAt") String expiresAt, @Param("sortOrder") int sortOrder);

    @Select("SELECT LAST_INSERT_ID()")
    long lastInsertId();

    @Update("UPDATE wool_tokens SET name=#{name}, category=#{category}, group_name=#{groupName}, token_value=#{tokenValue}, "
        + "base_url=#{baseUrl}, note=#{note}, available_models=#{availableModels}, model_image=#{modelImage}, total_quota=#{totalQuota}, remaining_quota=#{remainingQuota}, "
        + "status=#{status}, expires_at=#{expiresAt}, sort_order=#{sortOrder} WHERE id=#{id}")
    int update(@Param("id") long id, @Param("name") String name, @Param("category") String category,
               @Param("groupName") String groupName, @Param("tokenValue") String tokenValue, @Param("baseUrl") String baseUrl,
               @Param("note") String note, @Param("availableModels") String availableModels, @Param("modelImage") String modelImage,
               @Param("totalQuota") String totalQuota, @Param("remainingQuota") String remainingQuota,
               @Param("status") String status, @Param("expiresAt") String expiresAt, @Param("sortOrder") int sortOrder);

    @Update("UPDATE wool_tokens SET status=#{status} WHERE id=#{id}")
    int updateStatus(@Param("id") long id, @Param("status") String status);

    @Update("UPDATE wool_tokens SET status='已失效' WHERE status='可用' AND expires_at IS NOT NULL AND expires_at < NOW()")
    int expireOverdue();

    @Delete("DELETE FROM wool_tokens WHERE id = #{id}")
    int delete(long id);
}
