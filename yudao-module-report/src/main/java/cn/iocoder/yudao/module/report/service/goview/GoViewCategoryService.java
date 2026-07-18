package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.category.GoViewCategorySaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewCategoryDO;

import java.util.List;

public interface GoViewCategoryService {

    Long createCategory(GoViewCategorySaveReqVO reqVO);

    void updateCategory(GoViewCategorySaveReqVO reqVO);

    void deleteCategory(Long id);

    GoViewCategoryDO getCategory(Long id);

    List<GoViewCategoryDO> getCategoryList();
}
