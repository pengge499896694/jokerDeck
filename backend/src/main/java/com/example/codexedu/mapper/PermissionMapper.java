package com.example.codexedu.mapper;

import com.example.codexedu.entity.PermissionRow;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PermissionMapper {
    @Select("SELECT id, code, name, module_name FROM permissions ORDER BY id")
    List<PermissionRow> findAll();
}
