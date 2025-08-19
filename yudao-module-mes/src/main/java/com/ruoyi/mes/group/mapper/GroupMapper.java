package com.ruoyi.mes.group.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.mes.group.domain.Group;
import com.ruoyi.mes.group.domain.GroupUser;
import com.ruoyi.system.domain.SysUserRole;
import org.apache.ibatis.annotations.Param;

/**
 * 班组管理Mapper接口
 *
 * @author robin
 * @date 2022-03-17
 */
public interface GroupMapper
{
    /**
     * 查询班组管理
     *
     * @param id 班组管理主键
     * @return 班组管理
     */
    public Group selectGroupById(Long id);

    /**
     * 查询班组管理列表
     *
     * @param group 班组管理
     * @return 班组管理集合
     */
    public List<Group> selectGroupList(Group group);

    /**
     * 新增班组管理
     *
     * @param group 班组管理
     * @return 结果
     */
    public int insertGroup(Group group);

    /**
     * 修改班组管理
     *
     * @param group 班组管理
     * @return 结果
     */
    public int updateGroup(Group group);

    /**
     * 删除班组管理
     *
     * @param id 班组管理主键
     * @return 结果
     */
    public int deleteGroupById(Long id);

    /**
     * 批量删除班组管理
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGroupByIds(String[] ids);

    /**
     * 批量新增用户班组信息
     *
     * @return 结果
     */
    public int batchGroupUser(List<GroupUser> groupUserList);

    public int selectGroupUser(@Param("groupId") Long groupId, @Param("userId") Long userId);

    /**
     * 批量取消授权用户角色
     *
     * @param groupId 角色ID
     * @param userIds 需要删除的用户数据ID
     * @return 结果
     */
    public int deleteGroupUser( @Param("groupId") Long groupId,@Param("userIds") Long[] userIds);

    public List<Map<String,Object>> selectGroupUserList(@Param("groupId") Long groupId);
}
