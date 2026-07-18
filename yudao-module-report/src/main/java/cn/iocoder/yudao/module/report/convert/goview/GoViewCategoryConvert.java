package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.category.GoViewCategoryRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.vo.category.GoViewCategorySaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewCategoryDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewCategoryConvert {

    GoViewCategoryConvert INSTANCE = Mappers.getMapper(GoViewCategoryConvert.class);

    GoViewCategoryDO convert(GoViewCategorySaveReqVO bean);

    GoViewCategoryRespVO convert(GoViewCategoryDO bean);

    List<GoViewCategoryRespVO> convertList(List<GoViewCategoryDO> list);
}
