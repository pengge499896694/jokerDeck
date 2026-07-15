package com.example.codexedu.mapper;

import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SubscriberGroupMapper {
    @Select("SELECT id, name, sort_order FROM subscriber_groups ORDER BY sort_order ASC, id ASC")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "name", column = "name"),
        @Result(property = "sortOrder", column = "sort_order")
    })
    List<GroupBasic> findAllGroups();

    @Insert("INSERT INTO subscriber_groups (name, sort_order) VALUES (#{name}, #{sortOrder})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(GroupBasic group);

    @Update("UPDATE subscriber_groups SET name=#{name} WHERE id=#{id}")
    int rename(@Param("id") long id, @Param("name") String name);

    @Delete("DELETE FROM subscriber_groups WHERE id = #{id}")
    int delete(long id);

    // ---- 成员关联 ----

    @Select("SELECT subscriber_id FROM subscriber_group_members WHERE group_id = #{groupId}")
    List<Long> findMemberIds(long groupId);

    @Delete("DELETE FROM subscriber_group_members WHERE group_id = #{groupId}")
    int clearMembers(long groupId);

    @Insert("<script>INSERT INTO subscriber_group_members (group_id, subscriber_id) VALUES "
        + "<foreach collection='subscriberIds' item='sid' separator=','>(#{groupId}, #{sid})</foreach></script>")
    int addMembers(@Param("groupId") long groupId, @Param("subscriberIds") List<Long> subscriberIds);

    // 移除某订阅者的所有分组归属（删除订阅者时清理）
    @Delete("DELETE FROM subscriber_group_members WHERE subscriber_id = #{subscriberId}")
    int removeSubscriber(long subscriberId);

    // 按分组集合取已订阅邮箱（去重由调用方用 Set 处理）
    @Select("<script>SELECT DISTINCT s.email FROM subscribers s "
        + "JOIN subscriber_group_members m ON m.subscriber_id = s.id "
        + "WHERE s.status = '已订阅' AND m.group_id IN "
        + "<foreach collection='groupIds' item='gid' open='(' separator=',' close=')'>#{gid}</foreach></script>")
    List<String> findActiveEmailsByGroups(@Param("groupIds") List<Long> groupIds);

    /** 内部传输用的分组基础信息。 */
    class GroupBasic {
        public long id;
        public String name;
        public int sortOrder;
        public GroupBasic() {}
        public GroupBasic(String name, int sortOrder) { this.name = name; this.sortOrder = sortOrder; }
    }
}
