package com.example.codexedu.mapper;

import com.example.codexedu.entity.ToolItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ToolMapper {
    @Select("SELECT id, category_name, name, description, icon, route, required_plan FROM tools ORDER BY id")
    List<ToolItem> findAll();

    @Select("SELECT id, category_name, name, description, icon, route, required_plan FROM tools WHERE id = #{id}")
    ToolItem findById(long id);

    @Insert("INSERT INTO tools (category_name, name, description, icon, route, required_plan) VALUES (#{categoryName}, #{name}, #{description}, #{icon}, #{route}, #{requiredPlan})")
    int insert(ToolItem tool);

    @Update("UPDATE tools SET category_name=#{categoryName}, name=#{name}, description=#{description}, icon=#{icon}, route=#{route}, required_plan=#{requiredPlan} WHERE id=#{id}")
    int update(ToolItem tool);

    @Delete("DELETE FROM tools WHERE id = #{id}")
    int delete(long id);

    @Select("SELECT LAST_INSERT_ID()")
    long lastInsertId();
}
