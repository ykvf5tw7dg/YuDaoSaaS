package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.map.GoViewMapRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.map.GoViewMapSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewMapDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewMapConvert {

    GoViewMapConvert INSTANCE = Mappers.getMapper(GoViewMapConvert.class);

    GoViewMapDO convert(GoViewMapSaveReqVO bean);

    GoViewMapRespVO convert(GoViewMapDO bean);

    List<GoViewMapRespVO> convertList(List<GoViewMapDO> list);
}
