package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.fill.*;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFillDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFillDataDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface GoViewFillConvert {
    GoViewFillConvert INSTANCE = Mappers.getMapper(GoViewFillConvert.class);
    GoViewFillDO convert(GoViewFillSaveReqVO bean);
    GoViewFillRespVO convert(GoViewFillDO bean);
    PageResult<GoViewFillRespVO> convertPage(PageResult<GoViewFillDO> page);
    GoViewFillDataDO convert(GoViewFillDataSaveReqVO bean);
    GoViewFillDataRespVO convert(GoViewFillDataDO bean);
    PageResult<GoViewFillDataRespVO> convertDataPage(PageResult<GoViewFillDataDO> page);
}
