package com.example.codexedu.mapper;

import com.example.codexedu.entity.UserRow;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("SELECT id, username, nickname, role_name, member_plan, member_expires_at, level_name, status, email, registered_ip FROM users ORDER BY id")
    List<UserRow> findAll();

    @Select("SELECT id, username, nickname, role_name, member_plan, member_expires_at, level_name, status, email, registered_ip FROM users WHERE id = #{id}")
    UserRow findById(long id);

    @Select("SELECT id, username, nickname, role_name, member_plan, member_expires_at, level_name, status, email, registered_ip FROM users WHERE username = #{username}")
    UserRow findByUsername(String username);

    @Select("SELECT id, username, nickname, role_name, member_plan, member_expires_at, level_name, status, email, registered_ip FROM users WHERE email = #{email} AND email != '' LIMIT 1")
    UserRow findByEmail(String email);

    @Select("SELECT password FROM users WHERE username = #{username}")
    String findPasswordByUsername(String username);

    @Insert("INSERT INTO users (username, nickname, email, registered_ip, role_name, member_plan, member_expires_at, level_name, status) VALUES (#{username}, #{nickname}, #{email}, #{registeredIp}, #{roleName}, #{memberPlan}, #{memberExpiresAt}, #{levelName}, #{status})")
    int insert(UserRow user);

    @Update("UPDATE users SET nickname=#{nickname}, role_name=#{roleName}, member_plan=#{memberPlan}, member_expires_at=#{memberExpiresAt}, level_name=#{levelName}, status=#{status} WHERE id=#{id}")
    int update(UserRow user);

    @Update("UPDATE users SET password=#{password} WHERE username=#{username}")
    int updatePassword(@Param("username") String username, @Param("password") String password);

    @Delete("DELETE FROM users WHERE id = #{id}")
    int delete(long id);

    @Select("SELECT LAST_INSERT_ID()")
    long lastInsertId();

    @Select("SELECT COUNT(*) FROM users WHERE registered_ip = #{ip} AND created_at > DATE_SUB(NOW(), INTERVAL 30 DAY)")
    int countByIpLast30Days(String ip);

    @Select("SELECT registered_ip, COUNT(*) AS cnt FROM users WHERE registered_ip != '' GROUP BY registered_ip ORDER BY cnt DESC")
    List<java.util.Map<String, Object>> countGroupByIp();
}
