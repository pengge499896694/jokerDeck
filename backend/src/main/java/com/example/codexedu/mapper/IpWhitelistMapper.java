package com.example.codexedu.mapper;

import com.example.codexedu.entity.IpWhitelistRow;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface IpWhitelistMapper {
    @Select("SELECT id, ip, note, created_by AS createdBy, created_at AS createdAt FROM ip_whitelist ORDER BY created_at DESC")
    List<IpWhitelistRow> findAll();

    @Select("SELECT COUNT(*) FROM ip_whitelist WHERE ip = #{ip}")
    int countByIp(String ip);

    @Insert("INSERT INTO ip_whitelist (ip, note, created_by) VALUES (#{ip}, #{note}, #{createdBy})")
    int insert(IpWhitelistRow row);

    @Delete("DELETE FROM ip_whitelist WHERE id = #{id}")
    int delete(long id);

    @Delete("DELETE FROM ip_whitelist WHERE ip = #{ip}")
    int deleteByIp(String ip);
}
