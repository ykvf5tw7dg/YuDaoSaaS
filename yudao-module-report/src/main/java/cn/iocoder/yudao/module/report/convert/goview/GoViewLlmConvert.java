package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.llm.GoViewLlmRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.llm.GoViewLlmSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewLlmDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewLlmConvert {

    GoViewLlmConvert INSTANCE = Mappers.getMapper(GoViewLlmConvert.class);

    GoViewLlmDO convert(GoViewLlmSaveReqVO bean);

    GoViewLlmRespVO convert(GoViewLlmDO bean);

    List<GoViewLlmRespVO> convertList(List<GoViewLlmDO> list);
}
