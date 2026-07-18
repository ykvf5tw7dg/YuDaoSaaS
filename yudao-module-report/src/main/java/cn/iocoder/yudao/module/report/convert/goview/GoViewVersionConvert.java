package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.version.GoViewVersionRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.version.GoViewVersionSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewVersionDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewVersionConvert {

    GoViewVersionConvert INSTANCE = Mappers.getMapper(GoViewVersionConvert.class);

    GoViewVersionDO convert(GoViewVersionSaveReqVO bean);

    GoViewVersionRespVO convert(GoViewVersionDO bean);

    List<GoViewVersionRespVO> convertList(List<GoViewVersionDO> list);
}
