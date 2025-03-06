package cn.iocoder.yudao.module.haoka.service.product;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.module.haoka.dal.dataobject.onsaleproduct.OnSaleProductDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.module.haoka.service.onsaleproduct.OnSaleProductService;
import cn.iocoder.yudao.module.haoka.service.orders.OrdersService;
import cn.iocoder.yudao.module.haoka.utils.SnowflakeId;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.enums.LogRecordConstants;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.product.HaoKaProductDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorproductconfig.SuperiorProductConfigDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.haoka.dal.mysql.product.HaoKaProductMapper;
import cn.iocoder.yudao.module.haoka.dal.mysql.superiorproductconfig.SuperiorProductConfigMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.invalidParamException;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;

/**
 * 产品/渠道 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class HaoKaProductServiceImpl extends ServiceImpl<HaoKaProductMapper, HaoKaProductDO> implements HaoKaProductService {

    @Resource
    private HaoKaProductMapper haoKaProductMapper;
    @Resource
    private SuperiorProductConfigMapper superiorProductConfigMapper;

    @Resource
    private OrdersService ordersService;

    @Lazy
    @Resource
    private OnSaleProductService onSaleProductService;

    @Override
    @LogRecord(type = LogRecordConstants.HAOKA_PRODUCT,
            subType = LogRecordConstants.HAOKA_CREATE,
            bizNo = "{{#haoKaProduct.id}}",
            success = LogRecordConstants.HAOKA_PRODUCT_CREATE_SUCCESS)
    public Long createHaoKaProduct(HaoKaProductSaveReqVO createReqVO) {
        if ( createReqVO.getSku()!=null){
            HaoKaProductDO onSaleProductDO =
                    haoKaProductMapper.selectOne(new LambdaQueryWrapperX<HaoKaProductDO>().eq(HaoKaProductDO::getSku, createReqVO.getSku()));
            if (onSaleProductDO!=null){
                throw exception(PRODUCT_EXITS);
            }
        }

        // 插入
        HaoKaProductDO haoKaProduct = BeanUtils.toBean(createReqVO, HaoKaProductDO.class);
        haoKaProduct.setId(SnowflakeId.generate());
        haoKaProductMapper.insert(haoKaProduct);
        // 日志
        LogRecordContext.putVariable("haoKaProduct", haoKaProduct);
        return haoKaProduct.getId();
    }

    @Override
    @LogRecord(type = LogRecordConstants.HAOKA_PRODUCT,
            subType = LogRecordConstants.HAOKA_UPDATE,
            bizNo = "{{#updateReqVO.id}}",
            success = LogRecordConstants.HAOKA_PRODUCT_UPDATE_SUCCESS)
    public void updateHaoKaProduct(HaoKaProductSaveReqVO updateReqVO) {
        // 校验存在
        validateHaoKaProductExists(updateReqVO.getId());

        HaoKaProductDO old = haoKaProductMapper.selectById(updateReqVO.getId());
        if (old == null) {
            throw exception(HAO_KA_PRODUCT_NOT_EXISTS);
        }

        List<OnSaleProductDO> productDOList =
                onSaleProductService.list(new LambdaQueryWrapperX<OnSaleProductDO>()
                        .eq(OnSaleProductDO::getParentProductId, old.getId()));

        if (CollectionUtil.isNotEmpty(productDOList)){
            List<Long> productIds = productDOList.stream().map(OnSaleProductDO::getId).toList();
            List<OrdersDO> list = ordersService.list(new LambdaQueryWrapperX<OrdersDO>().in(OrdersDO::getProductId, productIds));
            if (CollectionUtil.isNotEmpty(list)) {
                throw invalidParamException("存在关联订单！");
            }
        }

        // 更新
        HaoKaProductDO updateObj = BeanUtils.toBean(updateReqVO, HaoKaProductDO.class);

        // 校验生产方式
        if (updateObj.getAutoType() != null && updateObj.getAutoType() == 2) {
            List<SuperiorProductConfigDO> superiorProductConfigDOS =
                    superiorProductConfigMapper.selectList(
                            new LambdaQueryWrapperX<SuperiorProductConfigDO>()
                                    .eqIfPresent(SuperiorProductConfigDO::getHaokaProductId,
                                            updateReqVO.getId()));
            if (superiorProductConfigDOS.isEmpty()) {
                throw invalidParamException("该产品未配置自动生产，请先配置自动生产！");
            }
        }

        haoKaProductMapper.updateById(updateObj);

        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(old, HaoKaProductSaveReqVO.class));
        LogRecordContext.putVariable("old", old);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteHaoKaProduct(Long id) {
        // 校验存在
        validateHaoKaProductExists(id);

        List<OnSaleProductDO> productDOList =
                onSaleProductService.list(new LambdaQueryWrapperX<OnSaleProductDO>()
                        .eq(OnSaleProductDO::getParentProductId, id));

        if (CollectionUtil.isNotEmpty(productDOList)){
            List<Long> productIds = productDOList.stream().map(OnSaleProductDO::getId).toList();
            List<OrdersDO> list = ordersService.list(new LambdaQueryWrapperX<OrdersDO>().in(OrdersDO::getProductId, productIds));
            if (CollectionUtil.isNotEmpty(list)) {
                throw invalidParamException("存在关联订单！");
            }
        }

        // 删除
        haoKaProductMapper.deleteById(id);

        // 删除子表
        deleteSuperiorProductConfigByHaokaProductId(id);
    }

    private void validateHaoKaProductExists(Long id) {
        if (haoKaProductMapper.selectById(id) == null) {
            throw exception(HAO_KA_PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public HaoKaProductDO getHaoKaProduct(Long id) {
        return haoKaProductMapper.selectById(id);
    }

    @Override
    public PageResult<HaoKaProductDO> getHaoKaProductPage(HaoKaProductPageReqVO pageReqVO) {
        return haoKaProductMapper.selectPage(pageReqVO);
    }

    // ==================== 子表（产品对接上游配置） ====================

    @Override
    public Long createSuperiorProductConfig(SuperiorProductConfigDO superiorProductConfig) {
        superiorProductConfigMapper.insert(superiorProductConfig);
        return superiorProductConfig.getId();
    }

    @Override
    public void updateSuperiorProductConfig(SuperiorProductConfigDO superiorProductConfig) {
        // 校验存在
        validateSuperiorProductConfigExists(superiorProductConfig.getId());
        // 更新
        superiorProductConfig.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        superiorProductConfigMapper.updateById(superiorProductConfig);
    }

    @Override
    public void deleteSuperiorProductConfig(Long id) {
        // 校验存在
        validateSuperiorProductConfigExists(id);
        // 删除
        superiorProductConfigMapper.deleteById(id);
    }


    private void validateSuperiorProductConfigExists(Long id) {
        if (superiorProductConfigMapper.selectById(id) == null) {
            throw exception(SUPERIOR_PRODUCT_CONFIG_NOT_EXISTS);
        }
    }

    private void deleteSuperiorProductConfigByHaokaProductId(Long haokaProductId) {
        superiorProductConfigMapper.deleteByHaokaProductId(haokaProductId);
    }

}
