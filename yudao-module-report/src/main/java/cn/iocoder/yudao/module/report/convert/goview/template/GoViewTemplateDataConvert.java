package cn.iocoder.yudao.module.report.convert.goview.template;

import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateDataRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateDataSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.template.GoViewTemplateDataDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewTemplateDataConvert {

    GoViewTemplateDataConvert INSTANCE = Mappers.getMapper(GoViewTemplateDataConvert.class);

    GoViewTemplateDataDO convert(GoViewTemplateDataSaveReqVO bean);

    GoViewTemplateDataRespVO convert(GoViewTemplateDataDO bean);

    List<GoViewTemplateDataRespVO> convertList(List<GoViewTemplateDataDO> list);
}
