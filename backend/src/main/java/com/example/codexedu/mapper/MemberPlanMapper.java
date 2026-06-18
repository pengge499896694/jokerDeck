package com.example.codexedu.mapper;

import com.example.codexedu.entity.MemberPlan;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MemberPlanMapper {
    @Select("SELECT id, code, name, days, description FROM member_plans ORDER BY id")
    List<MemberPlan> findAll();

    @Insert("INSERT INTO member_plans (code, name, days, description) VALUES (#{code}, #{name}, #{days}, #{description})")
    int insert(MemberPlan plan);

    @Update("UPDATE member_plans SET code=#{code}, name=#{name}, days=#{days}, description=#{description} WHERE id=#{id}")
    int update(MemberPlan plan);

    @Delete("DELETE FROM member_plans WHERE id = #{id}")
    int delete(long id);

    @Select("SELECT LAST_INSERT_ID()")
    long lastInsertId();
}
