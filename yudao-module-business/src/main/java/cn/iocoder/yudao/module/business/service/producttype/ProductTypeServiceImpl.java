package cn.iocoder.yudao.module.business.service.producttype;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.business.controller.admin.producttype.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.producttype.ProductTypeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.business.dal.mysql.producttype.ProductTypeMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.business.enums.ErrorCodeConstants.*;

/**
 * 产品分类 Service 实现类
 *
 * @author 德鲁艾萌
 */
@Service
@Validated
public class ProductTypeServiceImpl implements ProductTypeService {

    @Resource
    private ProductTypeMapper productTypeMapper;

    @Override
    public Long createProductType(ProductTypeSaveReqVO createReqVO) {
        // 插入
        ProductTypeDO productType = BeanUtils.toBean(createReqVO, ProductTypeDO.class);
        productTypeMapper.insert(productType);

        // 返回
        return productType.getId();
    }

    @Override
    public void updateProductType(ProductTypeSaveReqVO updateReqVO) {
        // 校验存在
        validateProductTypeExists(updateReqVO.getId());
        // 更新
        ProductTypeDO updateObj = BeanUtils.toBean(updateReqVO, ProductTypeDO.class);
        productTypeMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductType(Long id) {
        // 校验存在
        validateProductTypeExists(id);
        // 删除
        productTypeMapper.deleteById(id);
    }

    @Override
        public void deleteProductTypeListByIds(List<Long> ids) {
        // 校验存在
        validateProductTypeExists(ids);
        // 删除
        productTypeMapper.deleteByIds(ids);
        }

    private void validateProductTypeExists(List<Long> ids) {
        List<ProductTypeDO> list = productTypeMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(PRODUCT_TYPE_NOT_EXISTS);
        }
    }

    private void validateProductTypeExists(Long id) {
        if (productTypeMapper.selectById(id) == null) {
            throw exception(PRODUCT_TYPE_NOT_EXISTS);
        }
    }

    @Override
    public ProductTypeDO getProductType(Long id) {
        return productTypeMapper.selectById(id);
    }

    @Override
    public PageResult<ProductTypeDO> getProductTypePage(ProductTypePageReqVO pageReqVO) {
        return productTypeMapper.selectPage(pageReqVO);
    }

}