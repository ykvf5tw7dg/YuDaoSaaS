package cn.iocoder.yudao.module.system.dal.mysql.permission;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.permission.RoleOrgDO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface RoleOrgMapper extends BaseMapperX<RoleOrgDO> {

    default List<RoleOrgDO> selectListByRoleId(Long roleId) {
        return selectList(RoleOrgDO::getRoleId, roleId);
    }

    default List<RoleOrgDO> selectListByRoleIds(Collection<Long> roleIds) {
        return selectList(RoleOrgDO::getRoleId, roleIds);
    }

    default void deleteListByRoleId(Long roleId) {
        delete(new LambdaQueryWrapper<RoleOrgDO>().eq(RoleOrgDO::getRoleId, roleId));
    }

}
