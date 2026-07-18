package cn.iocoder.yudao.module.report.convert.goview.threed;

import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dConfigRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo.GoView3dConfigSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.threed.GoView3dConfigDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoView3dConfigConvert {

    GoView3dConfigConvert INSTANCE = Mappers.getMapper(GoView3dConfigConvert.class);

    GoView3dConfigDO convert(GoView3dConfigSaveReqVO bean);

    GoView3dConfigRespVO convert(GoView3dConfigDO bean);

    List<GoView3dConfigRespVO> convertList(List<GoView3dConfigDO> list);
}
