package cn.iocoder.yudao.module.erp.service.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesSaveReqVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductCategoryPropertiesMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.PRODUCT_CATEGORY_PROPERTIES_NOT_EXISTS;

/**
 * ERP 产品分类属性 Service 实现类
 *
 * @author Panda
 */
@Service
@Validated
public class ErpProductCategoryPropertiesServiceImpl implements ErpProductCategoryPropertiesService {

    @Resource
    private ErpProductCategoryPropertiesMapper erpProductCategoryPropertiesMapper;

    @Override
    public Long createProductCategoryProperties(ErpProductCategoryPropertiesSaveReqVO createReqVO) {
        // 插入
        ErpProductCategoryPropertiesDO productCategoryProperties = BeanUtils.toBean(createReqVO, ErpProductCategoryPropertiesDO.class);
        erpProductCategoryPropertiesMapper.insert(productCategoryProperties);
        // 返回
        return productCategoryProperties.getId();
    }

    @Override
    public void updateProductCategoryProperties(ErpProductCategoryPropertiesSaveReqVO updateReqVO) {
        // 校验存在
        validateProductCategoryPropertiesExists(updateReqVO.getId());
        // 更新
        ErpProductCategoryPropertiesDO updateObj = BeanUtils.toBean(updateReqVO, ErpProductCategoryPropertiesDO.class);
        erpProductCategoryPropertiesMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductCategoryProperties(Long id) {
        // 校验存在
        validateProductCategoryPropertiesExists(id);
        // 删除
        erpProductCategoryPropertiesMapper.deleteById(id);
    }

    private void validateProductCategoryPropertiesExists(Long id) {
        if (erpProductCategoryPropertiesMapper.selectById(id) == null) {
            throw exception(PRODUCT_CATEGORY_PROPERTIES_NOT_EXISTS);
        }
    }

    @Override
    public ErpProductCategoryPropertiesDO getProductCategoryProperties(Long id) {
        return erpProductCategoryPropertiesMapper.selectById(id);
    }

    @Override
    public PageResult<ErpProductCategoryPropertiesDO> getProductCategoryPropertiesPage(ErpProductCategoryPropertiesPageReqVO pageReqVO) {
        return erpProductCategoryPropertiesMapper.selectPage(pageReqVO);
    }

}