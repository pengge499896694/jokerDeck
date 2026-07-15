package com.example.codexedu.mapper;

import com.example.codexedu.entity.SubscriberRow;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SubscriberMapper {
    @Select("SELECT id, email, remark, status, DATE_FORMAT(created_at, '%Y-%m-%d %H:%i') AS created_at FROM subscribers ORDER BY id DESC")
    List<SubscriberRow> findAll();

    @Select("SELECT id, email, remark, status, DATE_FORMAT(created_at, '%Y-%m-%d %H:%i') AS created_at FROM subscribers WHERE email = #{email} LIMIT 1")
    SubscriberRow findByEmail(String email);

    @Select("SELECT email FROM subscribers WHERE status = '已订阅'")
    List<String> findActiveEmails();

    @Update("UPDATE subscribers SET remark=#{remark} WHERE id=#{id}")
    int updateRemark(@Param("id") long id, @Param("remark") String remark);

    @Select("SELECT status FROM subscribers WHERE email = #{email} LIMIT 1")
    String findStatusByEmail(String email);

    // 被拉黑的用户不允许重新订阅（保持已拉黑状态）
    @Insert("INSERT INTO subscribers (email, status) VALUES (#{email}, '已订阅') "
        + "ON DUPLICATE KEY UPDATE status = IF(status = '已拉黑', '已拉黑', '已订阅')")
    int upsertSubscribed(String email);

    @Update("UPDATE subscribers SET status='已退订' WHERE email=#{email}")
    int unsubscribe(String email);

    @Update("UPDATE subscribers SET status=#{status} WHERE id=#{id}")
    int updateStatus(@Param("id") long id, @Param("status") String status);

    @Delete("DELETE FROM subscribers WHERE id = #{id}")
    int delete(long id);
}
