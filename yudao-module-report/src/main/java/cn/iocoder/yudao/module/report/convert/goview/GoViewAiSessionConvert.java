package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.ai.GoViewAiSessionRespVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewAiSessionDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface GoViewAiSessionConvert {

    GoViewAiSessionConvert INSTANCE = Mappers.getMapper(GoViewAiSessionConvert.class);

    GoViewAiSessionRespVO convert(GoViewAiSessionDO bean);
}
