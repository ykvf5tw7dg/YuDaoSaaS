package cn.iocoder.yudao.module.system.dal.mysql.user;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.user.FireCompanyplaceUserDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FireCompanyplaceUserMapper extends BaseMapperX<FireCompanyplaceUserDO> {

    /**
     * 根据用户 ID 删除权限记录（逻辑删除）
     */
    default void deleteByUserId(Long userId) {
        delete(FireCompanyplaceUserDO::getUserId, userId);
    }

    /**
     * 根据用户 ID 查询权限记录列表
     */
    default List<FireCompanyplaceUserDO> selectListByUserId(Long userId) {
        return selectList(FireCompanyplaceUserDO::getUserId, userId);
    }

}
