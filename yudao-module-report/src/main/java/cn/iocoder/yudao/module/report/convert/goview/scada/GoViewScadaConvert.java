package cn.iocoder.yudao.module.report.convert.goview.scada;

import cn.iocoder.yudao.module.report.controller.admin.goview.scada.vo.GoViewScadaRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.scada.vo.GoViewScadaSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.scada.GoViewScadaDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewScadaConvert {

    GoViewScadaConvert INSTANCE = Mappers.getMapper(GoViewScadaConvert.class);

    GoViewScadaDO convert(GoViewScadaSaveReqVO bean);

    @Mapping(target = "deviceSecret", ignore = true)
    @Mapping(target = "password", ignore = true)
    GoViewScadaRespVO convert(GoViewScadaDO bean);

    @Mapping(target = "deviceSecret", ignore = true)
    @Mapping(target = "password", ignore = true)
    List<GoViewScadaRespVO> convertList(List<GoViewScadaDO> list);
}
