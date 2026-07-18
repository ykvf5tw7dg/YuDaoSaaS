package cn.iocoder.yudao.module.report.convert.goview.global;

import cn.iocoder.yudao.module.report.controller.admin.goview.global.vo.GoViewGlobalRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.global.vo.GoViewGlobalSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.global.GoViewGlobalDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewGlobalConvert {

    GoViewGlobalConvert INSTANCE = Mappers.getMapper(GoViewGlobalConvert.class);

    GoViewGlobalDO convert(GoViewGlobalSaveReqVO bean);

    GoViewGlobalRespVO convert(GoViewGlobalDO bean);

    List<GoViewGlobalRespVO> convertList(List<GoViewGlobalDO> list);
}
