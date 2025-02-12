package cn.iocoder.yudao.module.erp.service.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.ErpProductCategoryFaultPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.ErpProductCategoryFaultSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryFaultDO;
import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductCategoryFaultMapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;


import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 产品分类故障 Service 实现类
 *
 * @author Panda
 */
@Service
@Validated
public class ErpProductCategoryFaultServiceImpl implements ErpProductCategoryFaultService {

    @Resource
    private ErpProductCategoryFaultMapper productCategoryFaultMapper;

    @Override
    public Long createProductCategoryFault(ErpProductCategoryFaultSaveReqVO createReqVO) {
        // 插入
        ErpProductCategoryFaultDO productCategoryFault = BeanUtils.toBean(createReqVO, ErpProductCategoryFaultDO.class);
        productCategoryFaultMapper.insert(productCategoryFault);
        // 返回
        return productCategoryFault.getId();
    }

    @Override
    public void updateProductCategoryFault(ErpProductCategoryFaultSaveReqVO updateReqVO) {
        // 校验存在
        validateProductCategoryFaultExists(updateReqVO.getId());
        // 更新
        ErpProductCategoryFaultDO updateObj = BeanUtils.toBean(updateReqVO, ErpProductCategoryFaultDO.class);
        productCategoryFaultMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductCategoryFault(Long id) {
        // 校验存在
        validateProductCategoryFaultExists(id);
        // 删除
        productCategoryFaultMapper.deleteById(id);
    }

    private void validateProductCategoryFaultExists(Long id) {
        if (productCategoryFaultMapper.selectById(id) == null) {
            throw exception(PRODUCT_CATEGORY_FAULT_NOT_EXISTS);
        }
    }

    @Override
    public ErpProductCategoryFaultDO getProductCategoryFault(Long id) {
        return productCategoryFaultMapper.selectById(id);
    }

    @Override
    public PageResult<ErpProductCategoryFaultDO> getProductCategoryFaultPage(ErpProductCategoryFaultPageReqVO pageReqVO) {
        return productCategoryFaultMapper.selectPage(pageReqVO);
    }

}