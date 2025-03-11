package cn.iocoder.yudao.module.erp.service.propertiescategorymap;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.ErpProductCategoryPropertiesCategoryMapPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.ErpProductCategoryPropertiesCategoryMapSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesDO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductCategoryPropertiesCategoryMapDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductCategoryPropertiesCategoryMapMapper;

import java.util.List;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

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
        //校验是否有重复
        validateProductCategoryPropertiesCategoryMapExists(createReqVO);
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
        //修改后是否存在
        validateProductCategoryPropertiesCategoryMapExists(updateReqVO);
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
    private void validateProductCategoryPropertiesCategoryMapExists(ErpProductCategoryPropertiesCategoryMapSaveReqVO vo) {
        LambdaQueryWrapper<ErpProductCategoryPropertiesCategoryMapDO> erpProductCategoryPropertiesCategoryMapSaveReqVOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpProductCategoryPropertiesCategoryMapSaveReqVOLambdaQueryWrapper.eq(ErpProductCategoryPropertiesCategoryMapDO::getProductCategoryPropertiesId,vo.getProductCategoryPropertiesId());
        // 根据 productCategoryId 是否有值来动态添加查询条件
        if (vo.getProductCategoryId() != null) {
            erpProductCategoryPropertiesCategoryMapSaveReqVOLambdaQueryWrapper.eq(ErpProductCategoryPropertiesCategoryMapDO::getProductCategoryId, vo.getProductCategoryId());
        }
        // 根据 productCategoryPropertiesValue 是否有值来动态添加查询条件
        if (vo.getProductCategoryPropertiesValue() != null && !vo.getProductCategoryPropertiesValue().isEmpty()) {
            erpProductCategoryPropertiesCategoryMapSaveReqVOLambdaQueryWrapper.eq(ErpProductCategoryPropertiesCategoryMapDO::getProductCategoryPropertiesValue, vo.getProductCategoryPropertiesValue());
        }
        List<ErpProductCategoryPropertiesCategoryMapDO> erpProductCategoryPropertiesCategoryMapDOS = productCategoryPropertiesCategoryMapMapper.selectList(erpProductCategoryPropertiesCategoryMapSaveReqVOLambdaQueryWrapper);
        if (!erpProductCategoryPropertiesCategoryMapDOS.isEmpty()){
            throw exception(PRODUCT_CATEGORY_PROPERTIES_CATEGORY_MAP_EXISTS);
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