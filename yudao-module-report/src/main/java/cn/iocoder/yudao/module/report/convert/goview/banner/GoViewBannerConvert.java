package cn.iocoder.yudao.module.report.convert.goview.banner;

import cn.iocoder.yudao.module.report.controller.admin.goview.banner.vo.GoViewBannerRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.banner.vo.GoViewBannerSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.banner.GoViewBannerDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewBannerConvert {

    GoViewBannerConvert INSTANCE = Mappers.getMapper(GoViewBannerConvert.class);

    GoViewBannerDO convert(GoViewBannerSaveReqVO bean);

    GoViewBannerRespVO convert(GoViewBannerDO bean);

    List<GoViewBannerRespVO> convertList(List<GoViewBannerDO> list);
}
