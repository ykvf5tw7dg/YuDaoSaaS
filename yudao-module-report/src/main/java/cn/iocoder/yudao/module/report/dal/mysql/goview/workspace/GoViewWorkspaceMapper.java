package cn.iocoder.yudao.module.report.dal.mysql.goview.workspace;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GoViewWorkspaceMapper extends BaseMapperX<GoViewWorkspaceDO> {

    default GoViewWorkspaceDO selectPersonalByOwner(String owner, Integer type) {
        return selectOne(new LambdaQueryWrapperX<GoViewWorkspaceDO>()
                .eq(GoViewWorkspaceDO::getOwner, owner)
                .eq(GoViewWorkspaceDO::getType, type)
                .orderByAsc(GoViewWorkspaceDO::getId)
                .last("LIMIT 1"));
    }
}
