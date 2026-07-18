package cn.iocoder.yudao.module.report.convert.goview.nav;

import cn.iocoder.yudao.module.report.controller.admin.goview.nav.vo.GoViewNavRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.nav.vo.GoViewNavSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.nav.GoViewNavDO;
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
