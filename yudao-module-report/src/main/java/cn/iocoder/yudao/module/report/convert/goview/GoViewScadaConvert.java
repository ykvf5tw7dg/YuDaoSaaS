package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.scada.GoViewScadaRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.scada.GoViewScadaSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewScadaDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewScadaConvert {

    GoViewScadaConvert INSTANCE = Mappers.getMapper(GoViewScadaConvert.class);

    GoViewScadaDO convert(GoViewScadaSaveReqVO bean);

    GoViewScadaRespVO convert(GoViewScadaDO bean);

    List<GoViewScadaRespVO> convertList(List<GoViewScadaDO> list);
}
