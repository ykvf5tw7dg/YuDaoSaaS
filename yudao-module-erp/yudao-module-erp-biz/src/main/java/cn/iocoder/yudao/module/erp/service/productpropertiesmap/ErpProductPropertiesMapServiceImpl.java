package cn.iocoder.yudao.module.erp.service.productpropertiesmap;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductPropertiesMapDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductPropertiesMapMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 产品属性映射 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpProductPropertiesMapServiceImpl implements ErpProductPropertiesMapService {

    @Resource
    private ErpProductPropertiesMapMapper productPropertiesMapMapper;

    @Override
    public Long createProductPropertiesMap(ErpProductPropertiesMapSaveReqVO createReqVO) {
        // 插入
        ErpProductPropertiesMapDO productPropertiesMap = BeanUtils.toBean(createReqVO, ErpProductPropertiesMapDO.class);
        productPropertiesMapMapper.insert(productPropertiesMap);
        // 返回
        return productPropertiesMap.getId();
    }

    @Override
    public void updateProductPropertiesMap(ErpProductPropertiesMapSaveReqVO updateReqVO) {
        // 校验存在
        validateProductPropertiesMapExists(updateReqVO.getId());
        // 更新
        ErpProductPropertiesMapDO updateObj = BeanUtils.toBean(updateReqVO, ErpProductPropertiesMapDO.class);
        productPropertiesMapMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductPropertiesMap(Long id) {
        // 校验存在
        validateProductPropertiesMapExists(id);
        // 删除
        productPropertiesMapMapper.deleteById(id);
    }

    private void validateProductPropertiesMapExists(Long id) {
        if (productPropertiesMapMapper.selectById(id) == null) {
            throw exception(PRODUCT_PROPERTIES_MAP_NOT_EXISTS);
        }
    }

    @Override
    public ErpProductPropertiesMapDO getProductPropertiesMap(Long id) {
        return productPropertiesMapMapper.selectById(id);
    }

    @Override
    public PageResult<ErpProductPropertiesMapDO> getProductPropertiesMapPage(ErpProductPropertiesMapPageReqVO pageReqVO) {
        return productPropertiesMapMapper.selectPage(pageReqVO);
    }

}