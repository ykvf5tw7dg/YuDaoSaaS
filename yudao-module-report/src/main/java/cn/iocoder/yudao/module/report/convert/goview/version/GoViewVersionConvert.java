package cn.iocoder.yudao.module.report.convert.goview.version;

import cn.iocoder.yudao.module.report.controller.admin.goview.version.vo.GoViewVersionRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.version.vo.GoViewVersionSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.version.GoViewVersionDO;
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
