package cn.iocoder.yudao.module.report.convert.goview.assets;

import cn.iocoder.yudao.module.report.controller.admin.goview.assets.vo.GoViewAssetsRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.assets.vo.GoViewAssetsSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.assets.GoViewAssetsDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewAssetsConvert {

    GoViewAssetsConvert INSTANCE = Mappers.getMapper(GoViewAssetsConvert.class);

    GoViewAssetsDO convert(GoViewAssetsSaveReqVO bean);

    GoViewAssetsRespVO convert(GoViewAssetsDO bean);

    List<GoViewAssetsRespVO> convertList(List<GoViewAssetsDO> list);
}
