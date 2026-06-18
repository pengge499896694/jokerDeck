package com.example.codexedu.mapper;

import com.example.codexedu.entity.LevelRow;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface LevelMapper {
    @Select("SELECT id, name, min_points, benefits FROM user_levels ORDER BY id")
    List<LevelRow> findAll();
}
