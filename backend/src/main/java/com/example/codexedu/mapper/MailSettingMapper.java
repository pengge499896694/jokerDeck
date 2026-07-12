package com.example.codexedu.mapper;

import com.example.codexedu.entity.MailSettingRow;
import org.apache.ibatis.annotations.*;

@Mapper
public interface MailSettingMapper {
    @Select("SELECT id, enabled, host, port, username, password, ssl_enable, from_name, "
        + "DATE_FORMAT(updated_at, '%Y-%m-%d %H:%i') AS updated_at FROM mail_settings WHERE id = 1")
    MailSettingRow find();

    @Update("UPDATE mail_settings SET enabled=#{enabled}, host=#{host}, port=#{port}, "
        + "username=#{username}, password=#{password}, ssl_enable=#{sslEnable}, from_name=#{fromName} WHERE id = 1")
    int update(@Param("enabled") boolean enabled, @Param("host") String host, @Param("port") int port,
               @Param("username") String username, @Param("password") String password,
               @Param("sslEnable") boolean sslEnable, @Param("fromName") String fromName);
}
