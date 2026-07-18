package cn.iocoder.yudao.module.report.convert.goview.ai;

import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewLlmRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewLlmSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewLlmDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewLlmConvert {

    GoViewLlmConvert INSTANCE = Mappers.getMapper(GoViewLlmConvert.class);

    GoViewLlmDO convert(GoViewLlmSaveReqVO bean);

    @Mapping(target = "apiKey", ignore = true)
    GoViewLlmRespVO convert(GoViewLlmDO bean);

    @Mapping(target = "apiKey", ignore = true)
    List<GoViewLlmRespVO> convertList(List<GoViewLlmDO> list);
}
