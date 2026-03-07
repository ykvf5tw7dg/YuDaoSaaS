package com.jyc.module.pms.dal.dataobject;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.jyc.module.pms.controller.admin.dto.request.ProjectPageRequest;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PmsProjectMapper extends BaseMapperX<PmsProjectDO> {
    default PageResult<PmsProjectDO> selectPage(ProjectPageRequest pageReqVO, Long userId) {
        MPJLambdaWrapperX<PmsProjectDO> query = new MPJLambdaWrapperX<>();
        // 拼接数据权限的查询条件
//        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_CLUE.getType(),
//                PmsProjectDO::getId, userId, pageReqVO.getSceneType(), pageReqVO.getPool());
        // 拼接自身的查询条件
        query.selectAll(PmsProjectDO.class)
                .likeIfPresent(PmsProjectDO::getName, pageReqVO.getName())
                .eqIfPresent(PmsProjectDO::getType, pageReqVO.getType())
                .eqIfPresent(PmsProjectDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(PmsProjectDO::getId);
        return selectJoinPage(pageReqVO, PmsProjectDO.class, query);
    }
}
