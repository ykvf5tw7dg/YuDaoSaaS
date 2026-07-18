package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.threed.GoView3dRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.threed.GoView3dSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoView3dDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoView3dConvert {

    GoView3dConvert INSTANCE = Mappers.getMapper(GoView3dConvert.class);

    GoView3dDO convert(GoView3dSaveReqVO bean);

    GoView3dRespVO convert(GoView3dDO bean);

    List<GoView3dRespVO> convertList(List<GoView3dDO> list);
}
