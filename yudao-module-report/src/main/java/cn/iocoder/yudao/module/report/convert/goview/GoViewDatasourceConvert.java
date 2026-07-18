package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.datasource.GoViewDatasourceRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.datasource.GoViewDatasourceSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewDatasourceDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewDatasourceConvert {

    GoViewDatasourceConvert INSTANCE = Mappers.getMapper(GoViewDatasourceConvert.class);

    GoViewDatasourceDO convert(GoViewDatasourceSaveReqVO bean);

    GoViewDatasourceRespVO convert(GoViewDatasourceDO bean);

    List<GoViewDatasourceRespVO> convertList(List<GoViewDatasourceDO> list);
}
