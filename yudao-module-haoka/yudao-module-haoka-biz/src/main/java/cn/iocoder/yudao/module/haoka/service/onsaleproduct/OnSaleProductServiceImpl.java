package cn.iocoder.yudao.module.haoka.service.onsaleproduct;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPageReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductPreOrderRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.onsaleproduct.vo.OnSaleProductSaveReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.HaoKaProductRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapi.vo.SuperiorApiRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorproductconfig.vo.SuperiorProductConfigRespVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.onsaleproduct.OnSaleProductDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.product.HaoKaProductDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorproductconfig.SuperiorProductConfigDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.onsaleproduct.OnSaleProductMapper;
import cn.iocoder.yudao.module.haoka.enums.LogRecordConstants;
import cn.iocoder.yudao.module.haoka.service.orders.OrdersService;
import cn.iocoder.yudao.module.haoka.service.product.HaoKaProductService;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
import cn.iocoder.yudao.module.haoka.service.superiorproductconfig.SuperiorProductConfigService;
import cn.iocoder.yudao.module.haoka.utils.SnowflakeId;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.invalidParamException;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;

/**
 * 在售产品 Service 实现类
 *
 * @author 芋道源码
 */
@Lazy
@Service
@Validated
public class OnSaleProductServiceImpl extends ServiceImpl<OnSaleProductMapper,OnSaleProductDO> implements OnSaleProductService {

    @Resource
    private OnSaleProductMapper onSaleProductMapper;

    @Lazy
    @Resource
    private HaoKaProductService haoKaProductService;

    @Lazy
    @Resource
    private SuperiorProductConfigService superiorProductConfigService;

    @Lazy
    @Resource
    private SuperiorApiService superiorApiService;

    @Lazy
    @Resource
    private OrdersService ordersService;

    @Override
    @LogRecord(type = LogRecordConstants.HAOKA_SALE_PRODUCT,
            subType = LogRecordConstants.HAOKA_UPDATE,
            bizNo = "{{#create.id}}",
            success = LogRecordConstants.HAOKA_SALE_PRODUCT_CREATE_SUCCESS)
    public Long createOnSaleProduct(OnSaleProductSaveReqVO createReqVO) {
        // 插入
        OnSaleProductDO onSaleProduct = BeanUtils.toBean(createReqVO, OnSaleProductDO.class);

        if ( createReqVO.getSku()!=null){
            OnSaleProductDO onSaleProductDO =
                    onSaleProductMapper.selectOne(new LambdaQueryWrapperX<OnSaleProductDO>().eq(OnSaleProductDO::getSku, createReqVO.getSku()));
            if (onSaleProductDO!=null){
                throw exception(PRODUCT_EXITS);
            }
        }


        onSaleProductMapper.insert(onSaleProduct);
        onSaleProduct.setId(SnowflakeId.generate());

        // 日志
        LogRecordContext.putVariable("create", onSaleProduct);

        // 返回
        return onSaleProduct.getId();
    }

    @Override
    @LogRecord(type = LogRecordConstants.HAOKA_SALE_PRODUCT,
            subType = LogRecordConstants.HAOKA_UPDATE,
            bizNo = "{{#updateReqVO.id}}",
            success = LogRecordConstants.HAOKA_SALE_PRODUCT_UPDATE_SUCCESS)
    public void updateOnSaleProduct(OnSaleProductSaveReqVO updateReqVO) {
        // 校验存在
        validateOnSaleProductExists(updateReqVO.getId());
        // 更新
        OnSaleProductDO updateObj = BeanUtils.toBean(updateReqVO, OnSaleProductDO.class);
        OnSaleProductDO old = onSaleProductMapper.selectById(updateObj.getId());
        onSaleProductMapper.updateById(updateObj);
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(old, OnSaleProductSaveReqVO.class));
        LogRecordContext.putVariable("old", old);
    }

    @Override
    public void deleteOnSaleProduct(Long id) {
        // 校验存在
        validateOnSaleProductExists(id);

        List<OrdersDO> list = ordersService.list(new LambdaQueryWrapperX<OrdersDO>().eq(OrdersDO::getProductId, id));
        if (CollectionUtil.isNotEmpty(list)){
            throw invalidParamException("存在关联订单！");
        }
        // 删除
        onSaleProductMapper.deleteById(id);
    }

    private void validateOnSaleProductExists(Long id) {
        if (onSaleProductMapper.selectById(id) == null) {
            throw exception(ON_SALE_PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public OnSaleProductDO getOnSaleProduct(Long id) {
        return onSaleProductMapper.selectById(id);
    }

    @Override
    public PageResult<OnSaleProductDO> getOnSaleProductPage(OnSaleProductPageReqVO pageReqVO) {
        return onSaleProductMapper.selectPage(pageReqVO);
    }

    @Override
    public OnSaleProductPreOrderRespVO getOnSaleProductPreOrder(Long saleProductId) {
        OnSaleProductDO onSaleProduct = this.getOnSaleProduct(saleProductId);
        if (onSaleProduct == null || onSaleProduct.getParentProductId() == null) {
            return null;
        }
        HaoKaProductDO productServiceById = haoKaProductService.getById(onSaleProduct.getParentProductId());
        OnSaleProductPreOrderRespVO bean = BeanUtils.toBean(onSaleProduct, OnSaleProductPreOrderRespVO.class);
        bean.setParentProduct(BeanUtils.toBean(productServiceById, HaoKaProductRespVO.class));

        List<SuperiorProductConfigDO> list = superiorProductConfigService.list(new LambdaQueryWrapperX<SuperiorProductConfigDO>()
                .eqIfPresent(SuperiorProductConfigDO::getHaokaProductId, bean.getParentProductId()));



        if (!list.isEmpty()) {
            SuperiorProductConfigDO first = list.get(0);

            bean.setSuperiorProductConfigRespVO(BeanUtils.toBean(first, SuperiorProductConfigRespVO.class));

            SuperiorApiDO superiorApi = superiorApiService.getSuperiorApi(first.getHaokaSuperiorApiId());

            bean.setSuperiorApiRespVO(BeanUtils.toBean(superiorApi, SuperiorApiRespVO.class));



            ApiFrom apiFrom = ApiFrom.fromId(superiorApi.getApiFrom());
            bean.setApiFrom(apiFrom);
        }
        return bean;
    }

}
