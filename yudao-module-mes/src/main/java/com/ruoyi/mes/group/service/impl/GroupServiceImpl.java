package com.ruoyi.mes.group.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.group.domain.GroupUser;
import com.ruoyi.system.domain.SysUserRole;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.group.mapper.GroupMapper;
import com.ruoyi.mes.group.domain.Group;
import com.ruoyi.mes.group.service.IGroupService;
import com.ruoyi.common.core.text.Convert;

/**
 * 班组管理Service业务层处理
 *
 * @author robin
 * @date 2022-03-17
 */
@Service
public class GroupServiceImpl implements IGroupService
{
    @Autowired
    private GroupMapper groupMapper;

    /**
     * 查询班组管理
     *
     * @param id 班组管理主键
     * @return 班组管理
     */
    @Override
    public Group selectGroupById(Long id)
    {
        return groupMapper.selectGroupById(id);
    }

    /**
     * 查询班组管理列表
     *
     * @param group 班组管理
     * @return 班组管理
     */
    @Override
    public List<Group> selectGroupList(Group group)
    {
        return groupMapper.selectGroupList(group);
    }

    /**
     * 新增班组管理
     *
     * @param group 班组管理
     * @return 结果
     */
    @Override
    public int insertGroup(Group group)
    {
        group.setCreateTime(DateUtils.getNowDate());
        return groupMapper.insertGroup(group);
    }

    /**
     * 修改班组管理
     *
     * @param group 班组管理
     * @return 结果
     */
    @Override
    public int updateGroup(Group group)
    {
        group.setUpdateTime(DateUtils.getNowDate());
        return groupMapper.updateGroup(group);
    }

    /**
     * 批量删除班组管理
     *
     * @param ids 需要删除的班组管理主键
     * @return 结果
     */
    @Override
    public int deleteGroupByIds(String ids)
    {
        String[] arrId=Convert.toStrArray(ids);
        for(String id:arrId){
            groupMapper.deleteGroupUser(Long.parseLong(id),null);
        }
        return groupMapper.deleteGroupByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除班组管理信息
     *
     * @param id 班组管理主键
     * @return 结果
     */
    @Override
    public int deleteGroupById(Long id)
    {
        return groupMapper.deleteGroupById(id);
    }
    @Override
    public int batchGroupUser(Long groupId, String userIds){
        Long[] users = Convert.toLongArray(userIds);
        // 新增用户与角色管理
        List<GroupUser> list = new ArrayList<GroupUser>();
        for (Long userId : users)
        {
            if(groupMapper.selectGroupUser(groupId,userId)<1) {
                GroupUser ur = new GroupUser();
                ur.setUserId(userId);
                ur.setGroupId(groupId);
                list.add(ur);
            }
        }
        if(list.size()<1){
            return 0;
        }
        return groupMapper.batchGroupUser(list);
    }
    @Override
    public int deleteGroupUser(Long groupId, String userIds)
    {
        Long[] users = Convert.toLongArray(userIds);
        return groupMapper.deleteGroupUser(groupId,users);
    }
    @Override
    public List<Map<String,Object>> selectGroupUserList(Long groupId)
    {
        return groupMapper.selectGroupUserList(groupId);
    }


}
