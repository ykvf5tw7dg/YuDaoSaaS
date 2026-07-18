package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.reportconfig.GoViewReportRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.reportconfig.GoViewReportSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewReportDO;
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
