package cn.iocoder.yudao.module.report.convert.goview.ai;

import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiPromptRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiPromptSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewAiPromptDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewAiPromptConvert {

    GoViewAiPromptConvert INSTANCE = Mappers.getMapper(GoViewAiPromptConvert.class);

    GoViewAiPromptDO convert(GoViewAiPromptSaveReqVO bean);

    GoViewAiPromptRespVO convert(GoViewAiPromptDO bean);

    List<GoViewAiPromptRespVO> convertList(List<GoViewAiPromptDO> list);
}
