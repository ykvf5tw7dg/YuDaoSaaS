package cn.iocoder.yudao.module.report.convert.goview.template;

import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.template.GoViewTemplateDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewTemplateConvert {

    GoViewTemplateConvert INSTANCE = Mappers.getMapper(GoViewTemplateConvert.class);

    GoViewTemplateDO convert(GoViewTemplateSaveReqVO bean);

    GoViewTemplateRespVO convert(GoViewTemplateDO bean);

    List<GoViewTemplateRespVO> convertList(List<GoViewTemplateDO> list);
}
