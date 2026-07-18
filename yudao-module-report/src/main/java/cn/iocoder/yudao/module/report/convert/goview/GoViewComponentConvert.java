package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.component.GoViewComponentRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.component.GoViewComponentSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewComponentDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewComponentConvert {

    GoViewComponentConvert INSTANCE = Mappers.getMapper(GoViewComponentConvert.class);

    GoViewComponentDO convert(GoViewComponentSaveReqVO bean);

    GoViewComponentRespVO convert(GoViewComponentDO bean);

    List<GoViewComponentRespVO> convertList(List<GoViewComponentDO> list);
}
