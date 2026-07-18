package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.template.GoViewTemplateRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.template.GoViewTemplateSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewTemplateDO;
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
