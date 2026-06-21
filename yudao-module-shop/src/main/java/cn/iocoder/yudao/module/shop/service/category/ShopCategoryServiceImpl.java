package cn.iocoder.yudao.module.shop.service.category;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.category.vo.ShopCategoryPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.category.vo.ShopCategorySaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.category.ShopCategoryDO;
import cn.iocoder.yudao.module.shop.dal.mysql.category.ShopCategoryMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.product.ShopProductMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.shop.enums.ShopLogRecordConstants.*;

/**
 * 商品分类 Service 实现类。
 */
@Service
public class ShopCategoryServiceImpl implements ShopCategoryService {

    @Resource
    private ShopCategoryMapper categoryMapper;
    @Resource
    private ShopProductMapper productMapper;

    @Override
    @LogRecord(type = SHOP_CATEGORY_TYPE, subType = SHOP_CATEGORY_CREATE_SUB_TYPE, bizNo = "{{#category.id}}",
            success = "创建商品分类 {{#category.name}}")
    public Long createCategory(ShopCategorySaveReqVO createReqVO) {
        createReqVO.setName(normalizeName(createReqVO.getName()));
        validateCategoryNameUnique(null, createReqVO.getName());
        validateParentCategoryExists(createReqVO.getParentId());
        ShopCategoryDO category = BeanUtils.toBean(createReqVO, ShopCategoryDO.class);
        categoryMapper.insert(category);
        LogRecordContext.putVariable("category", category);
        return category.getId();
    }

    @Override
    @LogRecord(type = SHOP_CATEGORY_TYPE, subType = SHOP_CATEGORY_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}",
            success = "修改商品分类 {{#updateReqVO.name}}")
    public void updateCategory(ShopCategorySaveReqVO updateReqVO) {
        updateReqVO.setName(normalizeName(updateReqVO.getName()));
        validateCategoryExists(updateReqVO.getId());
        validateCategoryNameUnique(updateReqVO.getId(), updateReqVO.getName());
        validateParentCategoryExists(updateReqVO.getParentId());
        ShopCategoryDO updateObj = BeanUtils.toBean(updateReqVO, ShopCategoryDO.class);
        categoryMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_CATEGORY_TYPE, subType = SHOP_CATEGORY_DELETE_SUB_TYPE, bizNo = "{{#id}}",
            success = "删除商品分类 {{#id}}")
    public void deleteCategory(Long id) {
        validateCategoryExists(id);
        if (categoryMapper.selectCountByParentId(id) > 0) {
            throw exception(SHOP_CATEGORY_EXISTS_CHILDREN);
        }
        if (productMapper.selectCountByCategoryId(id) > 0) {
            throw exception(SHOP_CATEGORY_USED_BY_PRODUCT);
        }
        categoryMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_CATEGORY_TYPE, subType = SHOP_CATEGORY_DELETE_LIST_SUB_TYPE, bizNo = "0",
            success = "批量删除商品分类 {{#ids}}")
    public void deleteCategoryList(List<Long> ids) {
        ids.forEach(this::deleteCategory);
    }

    @Override
    public PageResult<ShopCategoryDO> getCategoryPage(ShopCategoryPageReqVO pageReqVO) {
        return categoryMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ShopCategoryDO> getCategoryList(ShopCategoryPageReqVO listReqVO) {
        return categoryMapper.selectList(listReqVO);
    }

    @Override
    public ShopCategoryDO getCategory(Long id) {
        return categoryMapper.selectById(id);
    }

    @Override
    public void validateCategoryExists(Long id) {
        if (id == null || id == 0 || categoryMapper.selectById(id) == null) {
            throw exception(SHOP_CATEGORY_NOT_EXISTS);
        }
    }

    private void validateParentCategoryExists(Long parentId) {
        if (parentId == null || parentId == 0) {
            return;
        }
        validateCategoryExists(parentId);
    }

    private void validateCategoryNameUnique(Long id, String name) {
        if (!StringUtils.hasText(name)) {
            return;
        }
        if (categoryMapper.selectCountByNameExcludeId(name, id) > 0) {
            throw exception(SHOP_CATEGORY_NAME_DUPLICATE, name);
        }
    }

    private String normalizeName(String name) {
        return StringUtils.hasText(name) ? name.trim() : name;
    }

}
