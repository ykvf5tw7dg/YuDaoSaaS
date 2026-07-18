package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.category.GoViewCategorySaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewCategoryConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewCategoryDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewCategoryMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_CATEGORY_NOT_EXISTS;

@Service
@Validated
public class GoViewCategoryServiceImpl implements GoViewCategoryService {

    @Resource
    private GoViewCategoryMapper categoryMapper;

    @Override
    public Long createCategory(GoViewCategorySaveReqVO reqVO) {
        GoViewCategoryDO category = GoViewCategoryConvert.INSTANCE.convert(reqVO);
        categoryMapper.insert(category);
        return category.getId();
    }

    @Override
    public void updateCategory(GoViewCategorySaveReqVO reqVO) {
        validateCategoryExists(reqVO.getId());
        GoViewCategoryDO updateObj = GoViewCategoryConvert.INSTANCE.convert(reqVO);
        categoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteCategory(Long id) {
        validateCategoryExists(id);
        categoryMapper.deleteById(id);
    }

    @Override
    public GoViewCategoryDO getCategory(Long id) {
        return categoryMapper.selectById(id);
    }

    @Override
    public List<GoViewCategoryDO> getCategoryList() {
        return categoryMapper.selectList();
    }

    private void validateCategoryExists(Long id) {
        if (categoryMapper.selectById(id) == null) {
            throw exception(GO_VIEW_CATEGORY_NOT_EXISTS);
        }
    }
}
