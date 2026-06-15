package cn.iocoder.yudao.module.system.dal.mysql.org;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.org.OrgSyncLogDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrgSyncLogMapper extends BaseMapperX<OrgSyncLogDO> {

    default List<OrgSyncLogDO> selectRecentList() {
        return selectList(new LambdaQueryWrapperX<OrgSyncLogDO>()
                .orderByDesc(OrgSyncLogDO::getCreateTime)
                .last("limit 20"));
    }
}
