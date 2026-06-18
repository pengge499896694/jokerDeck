package com.example.codexedu.mapper;

import com.example.codexedu.entity.RoleRow;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RoleMapper {
    @Select("SELECT id, code, name, description FROM roles ORDER BY id")
    @Results({
        @Result(column = "id", property = "id"),
        @Result(column = "id", property = "permissionCodes", many = @Many(select = "findPermissionCodesByRoleId"))
    })
    List<RoleRow> findAll();

    @Select("SELECT id, code, name, description FROM roles WHERE id = #{id}")
    @Results({
        @Result(column = "id", property = "permissionCodes", many = @Many(select = "findPermissionCodesByRoleId"))
    })
    RoleRow findById(long id);

    @Select("SELECT permission_code FROM role_permissions WHERE role_id = #{roleId}")
    List<String> findPermissionCodesByRoleId(long roleId);

    @Insert("INSERT INTO roles (code, name, description) VALUES (#{code}, #{name}, #{description})")
    int insert(RoleRow role);

    @Update("UPDATE roles SET code=#{code}, name=#{name}, description=#{description} WHERE id=#{id}")
    int update(RoleRow role);

    @Delete("DELETE FROM roles WHERE id = #{id}")
    int delete(long id);

    @Delete("DELETE FROM role_permissions WHERE role_id = #{roleId}")
    int deletePermissionsByRoleId(long roleId);

    @Insert("INSERT INTO role_permissions (role_id, permission_code) VALUES (#{roleId}, #{permissionCode})")
    int insertPermission(@Param("roleId") long roleId, @Param("permissionCode") String permissionCode);

    @Select("SELECT LAST_INSERT_ID()")
    long lastInsertId();
}
