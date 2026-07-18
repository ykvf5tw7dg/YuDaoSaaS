package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.nav.GoViewNavRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.nav.GoViewNavSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewNavDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewNavConvert {

    GoViewNavConvert INSTANCE = Mappers.getMapper(GoViewNavConvert.class);

    GoViewNavDO convert(GoViewNavSaveReqVO bean);

    GoViewNavRespVO convert(GoViewNavDO bean);

    List<GoViewNavRespVO> convertList(List<GoViewNavDO> list);
}
