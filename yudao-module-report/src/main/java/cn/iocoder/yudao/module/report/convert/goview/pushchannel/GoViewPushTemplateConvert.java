package cn.iocoder.yudao.module.report.convert.goview.pushchannel;

import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushTemplateRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushTemplateSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.pushchannel.GoViewPushTemplateDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewPushTemplateConvert {

    GoViewPushTemplateConvert INSTANCE = Mappers.getMapper(GoViewPushTemplateConvert.class);

    GoViewPushTemplateDO convert(GoViewPushTemplateSaveReqVO bean);

    GoViewPushTemplateRespVO convert(GoViewPushTemplateDO bean);

    List<GoViewPushTemplateRespVO> convertList(List<GoViewPushTemplateDO> list);
}
