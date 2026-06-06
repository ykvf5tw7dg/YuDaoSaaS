package cn.iocoder.yudao.module.system.dal.mysql.org;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.org.OrgSyncLogDetailDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Mapper
public interface OrgSyncLogDetailMapper extends BaseMapperX<OrgSyncLogDetailDO> {

    default List<OrgSyncLogDetailDO> selectListByLogIds(Collection<Long> logIds) {
        if (logIds == null || logIds.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList(new LambdaQueryWrapperX<OrgSyncLogDetailDO>()
                .in(OrgSyncLogDetailDO::getLogId, logIds)
                .orderByAsc(OrgSyncLogDetailDO::getLogId, OrgSyncLogDetailDO::getId));
    }
}
