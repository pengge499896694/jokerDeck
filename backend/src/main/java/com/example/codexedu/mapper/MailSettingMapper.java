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

    // 保底：id=1 单例行缺失时补建，确保 update(... WHERE id=1) 一定有目标行可命中
    @Insert("INSERT INTO mail_settings (id, enabled, host, port, username, password, ssl_enable, from_name) "
        + "SELECT 1, 0, '', 465, '', '', 1, 'JokerDeck' FROM DUAL "
        + "WHERE NOT EXISTS (SELECT 1 FROM mail_settings WHERE id = 1)")
    int ensureSingleton();
}
