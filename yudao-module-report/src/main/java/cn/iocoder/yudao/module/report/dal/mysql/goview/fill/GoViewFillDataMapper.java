package cn.iocoder.yudao.module.report.dal.mysql.goview.fill;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.report.controller.admin.goview.fill.vo.GoViewFillDataPageReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.fill.GoViewFillDataDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GoViewFillDataMapper extends BaseMapperX<GoViewFillDataDO> {

    default PageResult<GoViewFillDataDO> selectPage(GoViewFillDataPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoViewFillDataDO>()
                .eq(GoViewFillDataDO::getFillId, reqVO.getFillId())
                .eqIfPresent(GoViewFillDataDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(GoViewFillDataDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(GoViewFillDataDO::getId));
    }
}
