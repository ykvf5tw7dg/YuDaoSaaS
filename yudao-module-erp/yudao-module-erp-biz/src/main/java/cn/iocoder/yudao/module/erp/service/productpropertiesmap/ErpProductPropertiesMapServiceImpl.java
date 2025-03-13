package cn.iocoder.yudao.module.erp.service.productpropertiesmap;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.category.ErpProductCategoryPropertiesRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap.ErpProductPropertiesMapSaveReqVO;
import cn.iocoder.yudao.module.erp.service.product.ErpProductCategoryPropertiesService;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductPropertiesMapDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductPropertiesMapMapper;

import java.util.*;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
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

    @Resource
    private ErpProductService productService;

    @Resource
    private ErpProductCategoryPropertiesService productCategoryPropertiesService;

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
    public List<ErpProductPropertiesMapRespVO> buildProductPropertiesMapVOList(List<ErpProductPropertiesMapDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        //获得分类属性
        Map<Long, ErpProductCategoryPropertiesRespVO> productCategoryPropertiesRespVOMap = productCategoryPropertiesService.getProductCategoryPropertiesVOMap(convertSet(list, ErpProductPropertiesMapDO::getProductCategoryPropertiesId));
        //构建Set
        Set<Long> productIds = new HashSet<>();
        // 获得产品
        list.forEach(productPropertiesMapDO -> {
            productIds.add(productPropertiesMapDO.getProductId());
            productIds.add(productPropertiesMapDO.getProductPropertiesProductId());
        });
        Map<Long, ErpProductRespVO> productVOMap = productService.getProductVOMap(productIds);
        // 设置产品相关信息
        List<ErpProductPropertiesMapRespVO> erpProductPropertiesMapRespVOS = BeanUtils.toBean(list, ErpProductPropertiesMapRespVO.class, productPropertiesMapRespVO -> {
            productPropertiesMapRespVO.setProductName(productVOMap.get(productPropertiesMapRespVO.getProductId()).getName());
            productPropertiesMapRespVO.setProductPropertiesName(productVOMap.get(productPropertiesMapRespVO.getProductPropertiesProductId()).getName());
            productPropertiesMapRespVO.setProductCategoryPropertiesValue(productCategoryPropertiesRespVOMap.get(productPropertiesMapRespVO.getProductCategoryPropertiesId()).getProductPropertiesCn());
        });
        return erpProductPropertiesMapRespVOS;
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