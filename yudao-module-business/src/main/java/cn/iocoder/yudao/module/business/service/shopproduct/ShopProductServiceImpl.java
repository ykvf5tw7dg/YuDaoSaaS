package cn.iocoder.yudao.module.business.service.shopproduct;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.shopproduct.ShopProductDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.business.dal.mysql.shopproduct.ShopProductMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.business.enums.ErrorCodeConstants.*;

/**
 * 店铺商品 Service 实现类
 *
 * @author 德鲁艾萌
 */
@Service
@Validated
public class ShopProductServiceImpl implements ShopProductService {

    @Resource
    private ShopProductMapper shopProductMapper;

    @Override
    public Long createShopProduct(ShopProductSaveReqVO createReqVO) {
        // 插入
        ShopProductDO shopProduct = BeanUtils.toBean(createReqVO, ShopProductDO.class);
        shopProductMapper.insert(shopProduct);

        // 返回
        return shopProduct.getId();
    }

    @Override
    public void updateShopProduct(ShopProductSaveReqVO updateReqVO) {
        // 校验存在
        validateShopProductExists(updateReqVO.getId());
        // 更新
        ShopProductDO updateObj = BeanUtils.toBean(updateReqVO, ShopProductDO.class);
        shopProductMapper.updateById(updateObj);
    }

    @Override
    public void deleteShopProduct(Long id) {
        // 校验存在
        validateShopProductExists(id);
        // 删除
        shopProductMapper.deleteById(id);
    }

    @Override
        public void deleteShopProductListByIds(List<Long> ids) {
        // 校验存在
        validateShopProductExists(ids);
        // 删除
        shopProductMapper.deleteByIds(ids);
        }

    private void validateShopProductExists(List<Long> ids) {
        List<ShopProductDO> list = shopProductMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(SHOP_PRODUCT_NOT_EXISTS);
        }
    }

    private void validateShopProductExists(Long id) {
        if (shopProductMapper.selectById(id) == null) {
            throw exception(SHOP_PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public ShopProductDO getShopProduct(Long id) {
        return shopProductMapper.selectById(id);
    }

    @Override
    public PageResult<ShopProductDO> getShopProductPage(ShopProductPageReqVO pageReqVO) {
        return shopProductMapper.selectPage(pageReqVO);
    }

}