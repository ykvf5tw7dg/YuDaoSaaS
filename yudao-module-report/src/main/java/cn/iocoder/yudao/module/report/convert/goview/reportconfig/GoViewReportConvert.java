package cn.iocoder.yudao.module.report.convert.goview.reportconfig;

import cn.iocoder.yudao.module.report.controller.admin.goview.reportconfig.vo.GoViewReportRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.reportconfig.vo.GoViewReportSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.reportconfig.GoViewReportDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewReportConvert {

    GoViewReportConvert INSTANCE = Mappers.getMapper(GoViewReportConvert.class);

    GoViewReportDO convert(GoViewReportSaveReqVO bean);

    GoViewReportRespVO convert(GoViewReportDO bean);

    List<GoViewReportRespVO> convertList(List<GoViewReportDO> list);
}
