package com.example.codexedu.mapper;

import com.example.codexedu.entity.RedeemCodeRow;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RedeemCodeMapper {
    @Select("SELECT id, code, plan_name, assigned_by, status, expires_at FROM redeem_codes ORDER BY id")
    List<RedeemCodeRow> findAll();

    @Select("SELECT id, code, plan_name, assigned_by, status, expires_at FROM redeem_codes WHERE id = #{id}")
    RedeemCodeRow findById(long id);

    @Select("SELECT id, code, plan_name, assigned_by, status, expires_at FROM redeem_codes WHERE code = #{code}")
    RedeemCodeRow findByCode(String code);

    @Insert("INSERT INTO redeem_codes (code, plan_name, assigned_by, status, expires_at) VALUES (#{code}, #{planName}, #{assignedBy}, #{status}, #{expiresAt})")
    int insert(RedeemCodeRow row);

    @Update("UPDATE redeem_codes SET status=#{status} WHERE id=#{id}")
    int updateStatus(@Param("id") long id, @Param("status") String status);

    @Delete("DELETE FROM redeem_codes WHERE id = #{id}")
    int delete(long id);

    @Select("SELECT LAST_INSERT_ID()")
    long lastInsertId();
}
