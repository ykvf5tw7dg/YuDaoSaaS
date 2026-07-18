package cn.iocoder.yudao.module.report.convert.goview.fill;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.report.controller.admin.goview.fill.vo.*;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.fill.GoViewFillDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.fill.GoViewFillDataDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper
public interface GoViewFillConvert {
    GoViewFillConvert INSTANCE = Mappers.getMapper(GoViewFillConvert.class);
    GoViewFillDO convert(GoViewFillSaveReqVO bean);
    GoViewFillRespVO convert(GoViewFillDO bean);
    List<GoViewFillRespVO> convertList(List<GoViewFillDO> list);
    PageResult<GoViewFillRespVO> convertPage(PageResult<GoViewFillDO> page);
    @Mapping(target = "submitterId", ignore = true)
    @Mapping(target = "submitterName", ignore = true)
    @Mapping(target = "version", ignore = true)
    GoViewFillDataDO convert(GoViewFillDataSaveReqVO bean);
    GoViewFillDataRespVO convert(GoViewFillDataDO bean);
    PageResult<GoViewFillDataRespVO> convertDataPage(PageResult<GoViewFillDataDO> page);
}
