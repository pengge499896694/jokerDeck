package com.example.codexedu.mapper;

import org.apache.ibatis.annotations.*;

@Mapper
public interface EmailCodeMapper {
    @Insert("INSERT INTO email_verify_codes (email, code, expires_at) VALUES (#{email}, #{code}, DATE_ADD(NOW(), INTERVAL 10 MINUTE))")
    int insert(@Param("email") String email, @Param("code") String code);

    @Select("SELECT COUNT(*) FROM email_verify_codes WHERE email = #{email} AND created_at > DATE_SUB(NOW(), INTERVAL 60 SECOND)")
    int countRecent(String email);

    @Select("SELECT COUNT(*) FROM email_verify_codes WHERE email = #{email} AND code = #{code} AND used = 0 AND expires_at > NOW()")
    int countValid(@Param("email") String email, @Param("code") String code);

    @Update("UPDATE email_verify_codes SET used = 1 WHERE email = #{email} AND code = #{code}")
    int markUsed(@Param("email") String email, @Param("code") String code);
}
