package cn.iocoder.yudao.module.report.convert.goview.flow;

import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.flow.GoViewFlowDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewFlowConvert {

    GoViewFlowConvert INSTANCE = Mappers.getMapper(GoViewFlowConvert.class);

    GoViewFlowDO convert(GoViewFlowSaveReqVO bean);

    GoViewFlowRespVO convert(GoViewFlowDO bean);

    List<GoViewFlowRespVO> convertList(List<GoViewFlowDO> list);
}
