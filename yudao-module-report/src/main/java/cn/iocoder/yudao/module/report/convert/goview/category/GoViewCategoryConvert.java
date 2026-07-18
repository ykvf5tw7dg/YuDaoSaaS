package cn.iocoder.yudao.module.report.convert.goview.category;

import cn.iocoder.yudao.module.report.controller.admin.goview.category.vo.GoViewCategoryRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.category.vo.GoViewCategorySaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.category.GoViewCategoryDO;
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
