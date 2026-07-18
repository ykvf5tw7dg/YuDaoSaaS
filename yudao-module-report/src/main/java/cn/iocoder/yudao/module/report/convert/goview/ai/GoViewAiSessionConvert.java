package cn.iocoder.yudao.module.report.convert.goview.ai;

import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiSessionRespVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewAiSessionDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface GoViewAiSessionConvert {

    GoViewAiSessionConvert INSTANCE = Mappers.getMapper(GoViewAiSessionConvert.class);

    GoViewAiSessionRespVO convert(GoViewAiSessionDO bean);
}
