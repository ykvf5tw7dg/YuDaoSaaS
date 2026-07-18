package cn.iocoder.yudao.module.report.convert.goview.threed;

import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dVersionRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dVersionSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.threed.GoView3dVersionDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoView3dVersionConvert {

    GoView3dVersionConvert INSTANCE = Mappers.getMapper(GoView3dVersionConvert.class);

    GoView3dVersionDO convert(GoView3dVersionSaveReqVO bean);

    GoView3dVersionRespVO convert(GoView3dVersionDO bean);

    List<GoView3dVersionRespVO> convertList(List<GoView3dVersionDO> list);
}
