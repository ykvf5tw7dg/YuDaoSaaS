package cn.iocoder.yudao.module.erp.service.productcategorypropertiesvalue;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.value.ErpProductCategoryPropertiesValuePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.value.ErpProductCategoryPropertiesValueSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesValueDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductCategoryPropertiesValueMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.PRODUCT_CATEGORY_PROPERTIES_VALUE_NOT_EXISTS;

/**
 * ERP 产品分类属性值 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpProductCategoryPropertiesValueServiceImpl implements ErpProductCategoryPropertiesValueService {

    @Resource
    private ErpProductCategoryPropertiesValueMapper productCategoryPropertiesValueMapper;

    @Override
    public Long createProductCategoryPropertiesValue(ErpProductCategoryPropertiesValueSaveReqVO createReqVO) {
        // 插入
        ErpProductCategoryPropertiesValueDO productCategoryPropertiesValue = BeanUtils.toBean(createReqVO, ErpProductCategoryPropertiesValueDO.class);
        productCategoryPropertiesValueMapper.insert(productCategoryPropertiesValue);
        // 返回
        return productCategoryPropertiesValue.getId();
    }

    @Override
    public void updateProductCategoryPropertiesValue(ErpProductCategoryPropertiesValueSaveReqVO updateReqVO) {
        // 校验存在
        validateProductCategoryPropertiesValueExists(updateReqVO.getId());
        // 更新
        ErpProductCategoryPropertiesValueDO updateObj = BeanUtils.toBean(updateReqVO, ErpProductCategoryPropertiesValueDO.class);
        productCategoryPropertiesValueMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductCategoryPropertiesValue(Long id) {
        // 校验存在
        validateProductCategoryPropertiesValueExists(id);
        // 删除
        productCategoryPropertiesValueMapper.deleteById(id);
    }

    private void validateProductCategoryPropertiesValueExists(Long id) {
        if (productCategoryPropertiesValueMapper.selectById(id) == null) {
            throw exception(PRODUCT_CATEGORY_PROPERTIES_VALUE_NOT_EXISTS);
        }
    }

    @Override
    public ErpProductCategoryPropertiesValueDO getProductCategoryPropertiesValue(Long id) {
        return productCategoryPropertiesValueMapper.selectById(id);
    }

    @Override
    public PageResult<ErpProductCategoryPropertiesValueDO> getProductCategoryPropertiesValuePage(ErpProductCategoryPropertiesValuePageReqVO pageReqVO) {
        return productCategoryPropertiesValueMapper.selectPage(pageReqVO);
    }

}