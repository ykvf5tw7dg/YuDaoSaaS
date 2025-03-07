package cn.iocoder.yudao.module.erp.service.product;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPartDO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductCategoryPropertiesMapper;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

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

        // 校验类别属性数据库是否存在
        validateProductCategoryIdExists(createReqVO);

        // 插入
        ErpProductCategoryPropertiesDO productCategoryProperties = BeanUtils.toBean(createReqVO, ErpProductCategoryPropertiesDO.class);
        erpProductCategoryPropertiesMapper.insert(productCategoryProperties);
        // 返回
        return productCategoryProperties.getId();
    }

    @Override
    public void updateProductCategoryProperties(ErpProductCategoryPropertiesSaveReqVO updateReqVO) {
        // 1.1校验主键存在
        validateProductCategoryPropertiesExists(updateReqVO.getId());
        //1.2校验修改后的属性存在
        validateProductCategoryIdExists(updateReqVO);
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

    private void validateProductCategoryIdExists(ErpProductCategoryPropertiesSaveReqVO vo) {

        LambdaQueryWrapper<ErpProductCategoryPropertiesDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(ErpProductCategoryPropertiesDO::getProductCategoryId,vo.getProductCategoryId());
        lambdaQueryWrapper.eq(ErpProductCategoryPropertiesDO::getProductPropertiesCn,vo.getProductPropertiesCn());
        lambdaQueryWrapper.eq(ErpProductCategoryPropertiesDO::getProductPropertiesEn,vo.getProductPropertiesEn());
        List<ErpProductCategoryPropertiesDO> erpProductCategoryPartDOS = erpProductCategoryPropertiesMapper.selectList(lambdaQueryWrapper);
        if (!erpProductCategoryPartDOS.isEmpty()){
            throw exception(PRODUCT_CATEGORY_PROPERTIES_EXISTS);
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