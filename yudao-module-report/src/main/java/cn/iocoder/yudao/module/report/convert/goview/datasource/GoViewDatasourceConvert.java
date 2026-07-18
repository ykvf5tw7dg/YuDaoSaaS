package cn.iocoder.yudao.module.report.convert.goview.datasource;

import cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo.GoViewDatasourceRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo.GoViewDatasourceSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo.GoViewDatasourceTypeRespVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.datasource.GoViewDatasourceDO;
import cn.iocoder.yudao.module.report.enums.goview.GoViewDatasourceTypeEnum;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewDatasourceConvert {

    GoViewDatasourceConvert INSTANCE = Mappers.getMapper(GoViewDatasourceConvert.class);

    GoViewDatasourceDO convert(GoViewDatasourceSaveReqVO bean);

    GoViewDatasourceRespVO convert(GoViewDatasourceDO bean);

    List<GoViewDatasourceRespVO> convertList(List<GoViewDatasourceDO> list);

    GoViewDatasourceTypeRespVO convert(GoViewDatasourceTypeEnum bean);

    List<GoViewDatasourceTypeRespVO> convertTypeList(List<GoViewDatasourceTypeEnum> list);
}
