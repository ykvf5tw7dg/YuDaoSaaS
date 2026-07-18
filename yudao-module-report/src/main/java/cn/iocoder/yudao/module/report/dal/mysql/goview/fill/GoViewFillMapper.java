package cn.iocoder.yudao.module.report.dal.mysql.goview.fill;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.report.controller.admin.goview.fill.vo.GoViewFillPageReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.fill.GoViewFillDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GoViewFillMapper extends BaseMapperX<GoViewFillDO> {

    default PageResult<GoViewFillDO> selectPage(GoViewFillPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoViewFillDO>()
                .eqIfPresent(GoViewFillDO::getWorkspaceId, reqVO.getWorkspaceId())
                .eqIfPresent(GoViewFillDO::getCategoryId, reqVO.getCategoryId())
                .likeIfPresent(GoViewFillDO::getName, reqVO.getName())
                .eqIfPresent(GoViewFillDO::getStatus, reqVO.getStatus())
                .orderByAsc(GoViewFillDO::getSort)
                .orderByDesc(GoViewFillDO::getId));
    }
}
