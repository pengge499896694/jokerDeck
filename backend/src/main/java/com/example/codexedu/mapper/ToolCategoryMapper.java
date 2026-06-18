package com.example.codexedu.mapper;

import com.example.codexedu.entity.ToolCategory;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ToolCategoryMapper {
    @Select("SELECT id, name, icon, sort_order FROM tool_categories ORDER BY sort_order")
    List<ToolCategory> findAll();
}
