package cn.iocoder.yudao.module.erp.service.propertiescategorymap;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.ErpProductCategoryPropertiesCategoryMapPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.ErpProductCategoryPropertiesCategoryMapSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesCategoryMapDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductCategoryPropertiesCategoryMapMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.PRODUCT_CATEGORY_PROPERTIES_CATEGORY_MAP_NOT_EXISTS;

/**
 * ERP 产品分类属性绑定 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpProductCategoryPropertiesCategoryMapServiceImpl implements ErpProductCategoryPropertiesCategoryMapService {

    @Resource
    private ErpProductCategoryPropertiesCategoryMapMapper productCategoryPropertiesCategoryMapMapper;

    @Override
    public Long createProductCategoryPropertiesCategoryMap(ErpProductCategoryPropertiesCategoryMapSaveReqVO createReqVO) {
        // 插入
        ErpProductCategoryPropertiesCategoryMapDO productCategoryPropertiesCategoryMap = BeanUtils.toBean(createReqVO, ErpProductCategoryPropertiesCategoryMapDO.class);
        productCategoryPropertiesCategoryMapMapper.insert(productCategoryPropertiesCategoryMap);
        // 返回
        return productCategoryPropertiesCategoryMap.getId();
    }

    @Override
    public void updateProductCategoryPropertiesCategoryMap(ErpProductCategoryPropertiesCategoryMapSaveReqVO updateReqVO) {
        // 校验存在
        validateProductCategoryPropertiesCategoryMapExists(updateReqVO.getId());
        // 更新
        ErpProductCategoryPropertiesCategoryMapDO updateObj = BeanUtils.toBean(updateReqVO, ErpProductCategoryPropertiesCategoryMapDO.class);
        productCategoryPropertiesCategoryMapMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductCategoryPropertiesCategoryMap(Long id) {
        // 校验存在
        validateProductCategoryPropertiesCategoryMapExists(id);
        // 删除
        productCategoryPropertiesCategoryMapMapper.deleteById(id);
    }

    private void validateProductCategoryPropertiesCategoryMapExists(Long id) {
        if (productCategoryPropertiesCategoryMapMapper.selectById(id) == null) {
            throw exception(PRODUCT_CATEGORY_PROPERTIES_CATEGORY_MAP_NOT_EXISTS);
        }
    }

    @Override
    public ErpProductCategoryPropertiesCategoryMapDO getProductCategoryPropertiesCategoryMap(Long id) {
        return productCategoryPropertiesCategoryMapMapper.selectById(id);
    }

    @Override
    public PageResult<ErpProductCategoryPropertiesCategoryMapDO> getProductCategoryPropertiesCategoryMapPage(ErpProductCategoryPropertiesCategoryMapPageReqVO pageReqVO) {
        return productCategoryPropertiesCategoryMapMapper.selectPage(pageReqVO);
    }

}