package cn.iocoder.yudao.module.report.service.goview.category;

import cn.iocoder.yudao.module.report.controller.admin.goview.category.vo.GoViewCategorySaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.category.GoViewCategoryConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.category.GoViewCategoryDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.category.GoViewCategoryMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_CATEGORY_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 分类 Service 实现类
 *
 * 对标 avue-data blade_visual_category，提供分类的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewCategoryServiceImpl implements GoViewCategoryService {

    @Resource
    private GoViewCategoryMapper goViewCategoryMapper;

    @Override
    public Long createCategory(GoViewCategorySaveReqVO reqVO) {
        GoViewCategoryDO category = GoViewCategoryConvert.INSTANCE.convert(reqVO);
        goViewCategoryMapper.insert(category);
        return category.getId();
    }

    @Override
    public void updateCategory(GoViewCategorySaveReqVO reqVO) {
        validateCategoryExists(reqVO.getId());
        GoViewCategoryDO updateObj = GoViewCategoryConvert.INSTANCE.convert(reqVO);
        goViewCategoryMapper.updateById(updateObj);
    }

    @Override
    public void deleteCategory(Long id) {
        validateCategoryExists(id);
        goViewCategoryMapper.deleteById(id);
    }

    @Override
    public GoViewCategoryDO getCategory(Long id) {
        return goViewCategoryMapper.selectById(id);
    }

    @Override
    public List<GoViewCategoryDO> getCategoryList() {
        return goViewCategoryMapper.selectList();
    }

    private void validateCategoryExists(Long id) {
        if (goViewCategoryMapper.selectById(id) == null) {
            throw exception(GO_VIEW_CATEGORY_NOT_EXISTS);
        }
    }
}
